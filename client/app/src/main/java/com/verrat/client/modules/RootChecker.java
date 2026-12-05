package com.verrat.client.modules;

import java.io.File;

/** Checks for root using multiple methods. */
public class RootChecker {

    private static final String[] ROOT_BINARIES = {
        "/system/bin/su", "/system/xbin/su", "/sbin/su",
        "/system/su", "/system/bin/.ext/.su", "/system/usr/we-need-root/su-backup",
        "/system/xbin/mu"
    };

    private static final String[] ROOT_PACKAGES = {
        "com.noshufou.android.su", "com.thirdparty.superuser",
        "eu.chainfire.supersu", "com.topjohnwu.magisk",
        "me.weishu.kernelsu", "io.github.lsposed.manager"
    };

    public boolean isRooted() {
        return checkSuBinaries() || checkRootManagement() || checkBusybox();
    }

    private boolean checkSuBinaries() {
        for (String path : ROOT_BINARIES) {
            if (new File(path).exists()) return true;
        }
        return false;
    }

    private boolean checkRootManagement() {
        try {
            Process proc = Runtime.getRuntime().exec(new String[]{"which", "su"});
            byte[] buf = new byte[64];
            int len = proc.getInputStream().read(buf);
            return len > 0 && new String(buf, 0, len).trim().length() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    private boolean checkBusybox() {
        return new File("/system/bin/busybox").exists() ||
               new File("/system/xbin/busybox").exists();
    }
}
