package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.ArrayMap;
import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import androidx.media3.transformer.ExportException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class w30 {
    public boolean a;
    public boolean b;
    public int c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public w30(gf6 gf6Var, ws6 ws6Var) {
        this.d = new ArrayList();
        gf6Var.getClass();
        this.e = new i44(false, true);
        this.g = h50.e;
        this.h = k50.a;
        this.f = new f50(ws6Var);
    }

    public static boolean f(TotalCaptureResult totalCaptureResult, boolean z) {
        if (totalCaptureResult == null) {
            return false;
        }
        afc afcVar = new afc(s9e.b, totalCaptureResult);
        Set set = ss3.a;
        boolean z2 = afcVar.t() == 2 || afcVar.t() == 1 || ss3.a.contains(afcVar.s());
        boolean z3 = afcVar.p() == 2;
        boolean z4 = !z ? !(z3 || ss3.c.contains(afcVar.m())) : !(z3 || ss3.d.contains(afcVar.m()));
        boolean z5 = afcVar.u() == 2 || ss3.b.contains(afcVar.f());
        Objects.toString(afcVar.m());
        Objects.toString(afcVar.s());
        Objects.toString(afcVar.f());
        return z2 && z4 && z5;
    }

    public static boolean g(int i, TotalCaptureResult totalCaptureResult) {
        if (i == 0) {
            Integer num = totalCaptureResult != null ? (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE) : null;
            return num != null && num.intValue() == 4;
        }
        if (i != 1) {
            if (i == 2) {
                return false;
            }
            if (i != 3) {
                throw new AssertionError(i);
            }
        }
        return true;
    }

    public void a(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            b((ps1) it.next());
        }
    }

    public void b(ps1 ps1Var) {
        ArrayList arrayList = (ArrayList) this.d;
        if (arrayList.contains(ps1Var)) {
            return;
        }
        arrayList.add(ps1Var);
    }

    public void c(ia3 ia3Var) {
        for (z80 z80Var : ia3Var.f()) {
            fc9 fc9Var = (fc9) this.f;
            fc9Var.getClass();
            try {
                fc9Var.h(z80Var);
            } catch (IllegalArgumentException unused) {
            }
            ((fc9) this.f).g(z80Var, ia3Var.m(z80Var), ia3Var.h(z80Var));
        }
    }

    public pw1 d() {
        ArrayList arrayList = new ArrayList((HashSet) this.e);
        hga hgaVarA = hga.a((fc9) this.f);
        int i = this.c;
        boolean z = this.a;
        ArrayList arrayList2 = new ArrayList((ArrayList) this.d);
        boolean z2 = this.b;
        s9e s9eVar = s9e.b;
        ArrayMap arrayMap = new ArrayMap();
        nc9 nc9Var = (nc9) this.g;
        for (String str : nc9Var.a.keySet()) {
            arrayMap.put(str, nc9Var.a.get(str));
        }
        return new pw1(arrayList, hgaVarA, i, z, arrayList2, z2, new s9e(arrayMap), (ws1) this.h);
    }

    public yr1 e(int i, int i2, int i3) {
        xe6 xe6Var = (xe6) this.f;
        kp0 kp0Var = new kp0(xe6Var, 4);
        yr1 yr1Var = new yr1(this.c, (Executor) this.g, (ScheduledExecutorService) this.h, (zq1) this.d, this.b, kp0Var);
        ArrayList arrayList = yr1Var.h;
        zq1 zq1Var = (zq1) this.d;
        if (i == 0) {
            arrayList.add(new ur1(zq1Var));
        }
        if (i2 == 3) {
            arrayList.add(new es1(zq1Var, (Executor) this.g, (ScheduledExecutorService) this.h, new wwc(xe6Var)));
        } else if (this.a) {
            boolean z = ((ga3) this.e).b;
            if (z || this.c == 3 || i3 == 1) {
                arrayList.add(new gs1((zq1) this.d, i2, (Executor) this.g, (ScheduledExecutorService) this.h, !z && ((AtomicInteger) zq1Var.o.c).get() <= 0));
            } else {
                arrayList.add(new tr1(zq1Var, i2, kp0Var));
            }
        }
        Objects.toString(arrayList);
        return yr1Var;
    }

    public boolean h() {
        return !((ByteBuffer) this.h).hasRemaining() && this.c >= ((ArrayList) this.d).size() && ((i44) this.e).e();
    }

    public y30 i(gs4 gs4Var, xu5 xu5Var) throws ExportException {
        oyb.d(xu5Var.D != -1);
        try {
            y30 y30Var = new y30((h50) this.g, gs4Var, xu5Var);
            if (Objects.equals((h50) this.g, h50.e)) {
                h50 h50Var = y30Var.a;
                this.g = h50Var;
                ((f50) this.f).a(h50Var);
                ((f50) this.f).b();
            }
            ((ArrayList) this.d).add(new v30(y30Var));
            LinkedHashMap linkedHashMap = b24.a;
            synchronized (b24.class) {
            }
            return y30Var;
        } catch (AudioProcessor$UnhandledAudioFormatException e) {
            throw ExportException.b(e, "Error while registering input " + ((ArrayList) this.d).size());
        }
    }

    public w30(zq1 zq1Var, et1 et1Var, xe6 xe6Var, ryc rycVar, vd6 vd6Var) {
        this.c = 1;
        this.d = zq1Var;
        Integer num = (Integer) et1Var.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        this.b = num != null && num.intValue() == 2;
        this.g = rycVar;
        this.h = vd6Var;
        this.f = xe6Var;
        this.e = new ga3(xe6Var, 8);
        this.a = pa2.w(new rgc(23, et1Var));
    }

    public w30() {
        this.e = new HashSet();
        this.f = fc9.c();
        this.c = -1;
        this.a = false;
        this.d = new ArrayList();
        this.b = false;
        this.g = nc9.a();
    }

    public w30(pw1 pw1Var) {
        HashSet hashSet = new HashSet();
        this.e = hashSet;
        this.f = fc9.c();
        this.c = -1;
        this.a = false;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = false;
        this.g = nc9.a();
        hashSet.addAll(pw1Var.a);
        this.f = fc9.e(pw1Var.b);
        this.c = pw1Var.c;
        arrayList.addAll(pw1Var.e);
        this.b = pw1Var.f;
        ArrayMap arrayMap = new ArrayMap();
        s9e s9eVar = pw1Var.g;
        for (String str : s9eVar.a.keySet()) {
            arrayMap.put(str, s9eVar.a.get(str));
        }
        this.g = new nc9(arrayMap);
        this.a = pw1Var.d;
    }
}
