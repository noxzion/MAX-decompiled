package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes.dex */
public final class fr4 implements dr4 {
    public static final mod a = new mod(14, new fr4());
    public static final Set b = Collections.singleton(zq4.d);

    @Override // defpackage.dr4
    public final Set a() {
        return b;
    }

    @Override // defpackage.dr4
    public final DynamicRangeProfiles b() {
        return null;
    }

    @Override // defpackage.dr4
    public final Set c(zq4 zq4Var) {
        e07.j("DynamicRange is not supported: " + zq4Var, zq4.d.equals(zq4Var));
        return b;
    }
}
