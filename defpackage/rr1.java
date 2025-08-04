package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;

/* loaded from: classes.dex */
public class rr1 {
    public static final rr1 a = new rr1();

    public void a(pye pyeVar, w30 w30Var) {
        pw1 pw1Var = (pw1) pyeVar.d(pye.l0, null);
        ia3 ia3Var = hga.c;
        z80 z80Var = pw1.i;
        HashSet hashSet = new HashSet();
        fc9 fc9VarC = fc9.c();
        ArrayList arrayList = new ArrayList();
        nc9 nc9VarA = nc9.a();
        ArrayList arrayList2 = new ArrayList(hashSet);
        hga hgaVarA = hga.a(fc9VarC);
        ArrayList arrayList3 = new ArrayList(arrayList);
        s9e s9eVar = s9e.b;
        ArrayMap arrayMap = new ArrayMap();
        Map map = nc9VarA.a;
        for (String str : map.keySet()) {
            arrayMap.put(str, map.get(str));
        }
        s9e s9eVar2 = new s9e(arrayMap);
        int i = -1;
        new pw1(arrayList2, hgaVarA, -1, false, arrayList3, false, s9eVar2, null);
        if (pw1Var != null) {
            w30Var.a(pw1Var.e);
            i = pw1Var.c;
            ia3Var = pw1Var.b;
        }
        w30Var.f = fc9.e(ia3Var);
        w30Var.c = ((Integer) pyeVar.d(js1.X, Integer.valueOf(i))).intValue();
        w30Var.b(new ow1((CameraCaptureSession.CaptureCallback) pyeVar.d(js1.x0, new qr1())));
        w30Var.c(lv1.q(pyeVar).p());
    }
}
