package com.qswqn.liquidos18;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import de.robv.android.xposed.XposedBridge;
public class ModuleEntry implements IXposedHookLoadPackage {
 @Override public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
  if ("com.android.systemui".equals(lpparam.packageName)) XposedBridge.log("Realme LiquidOS 18 Alpha: SystemUI detected; visual hooks intentionally disabled in this safe scaffold.");
 }
}
