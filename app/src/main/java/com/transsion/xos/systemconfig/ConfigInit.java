package com.transsion.xos.systemconfig;

import android.os.Build;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

public class ConfigInit implements IXposedHookLoadPackage {
    @Override
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        if (!"com.android.vending".equals(lpparam.packageName)) return;

        XposedHelpers.setStaticObjectField(Build.class, "BRAND", "Infinix");
        XposedHelpers.setStaticObjectField(Build.class, "MANUFACTURER", "Infinix");
        XposedHelpers.setStaticObjectField(Build.class, "DEVICE", "Infinix-X6880");
        XposedHelpers.setStaticObjectField(Build.class, "MODEL", "Infinix X6880");
        XposedHelpers.setStaticObjectField(Build.class, "PRODUCT", "X6880-OP");
        XposedHelpers.setStaticObjectField(Build.class, "FINGERPRINT",
            "Infinix/X6880-OP/Infinix-X6880:15/AP3A.240905.015.A2/185001:user/release-keys");
    }
}
