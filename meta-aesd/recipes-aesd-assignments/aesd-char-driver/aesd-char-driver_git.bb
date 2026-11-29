SUMMARY = "Builds and installs aesd-char-driver plus scripts to load it on startup and create device"
DESCRIPTION = "${SUMMARY}"

require ../aesd-common.inc

B = "${S}/aesd-char-driver"

inherit module update-rc.d

INITSCRIPT_NAME:${PN} = "aesdchar-driver-start-stop"

# Note: The inherit of module clears FILES therefore /etc is missing. Supplementing here for init-script
FILES:${PN} += "${bindir}/aesdchar_load ${bindir}/aesdchar_unload /etc"
RDEPENDS:${PN} += "kmod"

# Makefile requires kernel dir as parameter
EXTRA_OEMAKE += "KERNELDIR=${STAGING_KERNEL_DIR}" 

do_install:append () {
  
	install -d ${D}${bindir}
	install -m 0755 ${S}/aesd-char-driver/aesdchar_load ${D}${bindir}/
	install -m 0755 ${S}/aesd-char-driver/aesdchar_unload ${D}${bindir}/    	
	install -d ${D}${sysconfdir}/init.d
	install -m 0755 ${S}/aesd-char-driver/aesdchar-driver-start-stop ${D}${sysconfdir}/init.d	
}
