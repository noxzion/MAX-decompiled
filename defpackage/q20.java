package defpackage;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;

/* loaded from: classes.dex */
public abstract class q20 {
    private static gt6 a() {
        ft6 ft6Var = new ft6(4);
        ft6Var.b(8, 7);
        int i = oze.a;
        if (i >= 31) {
            ft6Var.b(26, 27);
        }
        if (i >= 33) {
            ft6Var.a(30);
        }
        return ft6Var.l();
    }

    public static boolean b(AudioManager audioManager, i30 i30Var) {
        AudioDeviceInfo[] devices;
        if (i30Var == null) {
            audioManager.getClass();
            devices = audioManager.getDevices(2);
        } else {
            devices = new AudioDeviceInfo[]{i30Var.a};
        }
        gt6 gt6VarA = a();
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            if (gt6VarA.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                return true;
            }
        }
        return false;
    }
}
