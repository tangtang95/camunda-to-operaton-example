{
  description = "Flake for java development with podman";
  inputs = {
    nixpkgs.url = "github:nixos/nixpkgs?ref=nixos-unstable";
  };
  outputs = {nixpkgs, ...}: let
    system = "x86_64-linux";
    pkgs = import nixpkgs {inherit system;};
    # Provides a script that copies required files to ~/
    podmanSetupScript = let
      registriesConf = pkgs.writeText "registries.conf" ''
        [registries.search]
        registries = ['docker.io']
        [registries.block]
        registries = []
      '';
    in
      pkgs.writeScript "podman-setup" ''
        #!${pkgs.runtimeShell}
        # Dont overwrite customised configuration
        if ! test -f ~/.config/containers/policy.json; then
          install -Dm555 ${pkgs.skopeo.src}/default-policy.json ~/.config/containers/policy.json
        fi
        if ! test -f ~/.config/containers/registries.conf; then
          install -Dm555 ${registriesConf} ~/.config/containers/registries.conf
        fi
      '';

    # Provides a fake "docker" binary mapping to podman
    dockerCompat = pkgs.runCommandNoCC "docker-podman-compat" {} ''
      mkdir -p $out/bin
      ln -s ${pkgs.podman}/bin/podman $out/bin/docker
      ln -s ${pkgs.podman-compose}/bin/podman-compose $out/bin/docker-compose
    '';
  in {
    devShells."${system}".default = pkgs.mkShell {
      packages = with pkgs; [
        maven
        openjdk17-bootstrap
        dockerCompat
        podman # Docker compat
        podman-compose
        runc # Container runtime
        conmon # Container runtime monitor
        skopeo # Interact with container registry
        slirp4netns # User-mode networking for unprivileged namespaces
        fuse-overlayfs # CoW for images, much faster than default vfs
      ];
      shellHook = ''
        # Install required configuration
        ${podmanSetupScript}
      '';
    };
  };
}
