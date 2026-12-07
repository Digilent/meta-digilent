SUMMARY = "Digilent base image"

IMAGE_FEATURES += "splash ssh-server-openssh debug-tweaks"

IMAGE_INSTALL = "\
    packagegroup-core-boot \
    packagegroup-core-full-cmdline \
    ${CORE_IMAGE_EXTRA_INSTALL} \
    i2c-tools \
    libgpiod \
    libgpiod-tools \
    htop \
    test-suite \
    btop \
    bash \
    "


IMAGE_INSTALL:append = " kernel-module-ehset"

#Example of customization
IMAGE_INSTALL:append:genesys = " vim"
IMAGE_INSTALL:append:genesys-3eg = " vim"
IMAGE_INSTALL:append:genesys-5ev = " vim"


IMAGE_FSTYPES:append = " wic"

WKS_FILE = "base.wks.in"
# WKS_FILE = "xilinx-default-sd.wks"

inherit core-image
