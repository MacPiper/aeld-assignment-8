SUMMARY = "Builds and installs aesd-char-driver plus scripts to load it on startup and create device"
DESCRIPTION = "${SUMMARY}"

# See https://git.yoctoproject.org/poky/tree/meta/files/common-licenses
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

# TODO [DONE]: Set this  with the path to your assignments repo.  Use https protocol and a public
# repo, or see assignment instructions for use with ssh keys
SRC_URI = "git://git@github.com/cu-ecen-aeld/assignments-3-and-later-MacPiper;protocol=ssh;branch=main"

PV = "1.0+git${SRCPV}"
# TODO [DONE]: set to reference a specific commit hash in your assignment repo
SRCREV = "a7f9a72d325cfcf4c9cedab230c2c59eebfe8880"

B = "${S}/aesd-char-driver"

inherit module update-rc.d

INITSCRIPT_PACKAGES = "${PN}"
INITSCRIPT_NAME:${PN} = "aesdchar-driver-start-stop"

# Note: The inherit of module clears FILES therefore /etc is missing. Supplementing here for init-script
FILES:${PN} += "${bindir}/aesdchar_load ${bindir}/aesdchar_unload /etc"


# Makefile requires kernel dir as parameter
EXTRA_OEMAKE += "KERNELDIR=${STAGING_KERNEL_DIR}" 

do_install:append () {
  
	install -d ${D}${bindir}
	install -m 0755 ${S}/aesd-char-driver/aesdchar_load ${D}${bindir}/
	install -m 0755 ${S}/aesd-char-driver/aesdchar_unload ${D}${bindir}/    	
	install -d ${D}${sysconfdir}/init.d
	install -m 0755 ${S}/aesd-char-driver/aesdchar-driver-start-stop ${D}${sysconfdir}/init.d	
}
RPROVIDES:${PN} += "kernel-module-aesd-char-driver"