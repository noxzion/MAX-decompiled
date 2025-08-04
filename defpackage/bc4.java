package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.media.Spatializer;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.RandomAccess;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import org.webrtc.MediaStreamTrack;

/* loaded from: classes.dex */
public final class bc4 extends eu7 implements h9c {
    public static final kga j = kga.a(new yz(19));
    public final Object c;
    public final Context d;
    public final om3 e;
    public final boolean f;
    public nb4 g;
    public final e06 h;
    public k20 i;

    public bc4(Context context) {
        this(context, new om3());
    }

    public static int c(int i, int i2) {
        if (i == 0 || i != i2) {
            return Integer.bitCount(i & i2);
        }
        return Integer.MAX_VALUE;
    }

    public static void d(woe woeVar, mpe mpeVar, HashMap map) {
        for (int i = 0; i < woeVar.a; i++) {
            fpe fpeVar = (fpe) mpeVar.A.get(woeVar.a(i));
            if (fpeVar != null) {
                uoe uoeVar = fpeVar.a;
                fpe fpeVar2 = (fpe) map.get(Integer.valueOf(uoeVar.c));
                if (fpeVar2 == null || (fpeVar2.b.isEmpty() && !fpeVar.b.isEmpty())) {
                    map.put(Integer.valueOf(uoeVar.c), fpeVar);
                }
            }
        }
    }

    public static int e(xu5 xu5Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(xu5Var.d)) {
            return 4;
        }
        String strH = h(str);
        String strH2 = h(xu5Var.d);
        if (strH2 == null || strH == null) {
            return (z && strH2 == null) ? 1 : 0;
        }
        if (strH2.startsWith(strH) || strH.startsWith(strH2)) {
            return 3;
        }
        int i = oze.a;
        return strH2.split("-", 2)[0].equals(strH.split("-", 2)[0]) ? 2 : 0;
    }

    public static String h(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static boolean i(nb4 nb4Var, int i, xu5 xu5Var) {
        if ((i & 3584) == 0) {
            return false;
        }
        ipe ipeVar = nb4Var.s;
        if (ipeVar.c && (i & 2048) == 0) {
            return false;
        }
        if (ipeVar.b) {
            return !(xu5Var.E != 0 || xu5Var.F != 0) || ((i & LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY) != 0);
        }
        return true;
    }

    public static Pair j(int i, cu7 cu7Var, int[][][] iArr, ub4 ub4Var, Comparator comparator) {
        RandomAccess randomAccessN;
        boolean z;
        cu7 cu7Var2 = cu7Var;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < cu7Var2.a) {
            if (i == cu7Var2.b[i2]) {
                woe woeVar = cu7Var2.c[i2];
                for (int i3 = 0; i3 < woeVar.a; i3++) {
                    uoe uoeVarA = woeVar.a(i3);
                    e8c e8cVarM = ub4Var.m(i2, uoeVarA, iArr[i2][i3]);
                    int i4 = uoeVarA.a;
                    boolean[] zArr = new boolean[i4];
                    for (int i5 = 0; i5 < i4; i5++) {
                        wb4 wb4Var = (wb4) e8cVarM.get(i5);
                        int iA = wb4Var.a();
                        if (!zArr[i5] && iA != 0) {
                            if (iA == 1) {
                                randomAccessN = ws6.n(wb4Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(wb4Var);
                                for (int i6 = i5 + 1; i6 < i4; i6++) {
                                    wb4 wb4Var2 = (wb4) e8cVarM.get(i6);
                                    if (wb4Var2.a() == 2 && wb4Var.b(wb4Var2)) {
                                        arrayList2.add(wb4Var2);
                                        z = true;
                                        zArr[i6] = true;
                                    } else {
                                        z = true;
                                    }
                                }
                                randomAccessN = arrayList2;
                            }
                            arrayList.add(randomAccessN);
                        }
                    }
                }
            }
            i2++;
            cu7Var2 = cu7Var;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i7 = 0; i7 < list.size(); i7++) {
            iArr2[i7] = ((wb4) list.get(i7)).c;
        }
        wb4 wb4Var3 = (wb4) list.get(0);
        return Pair.create(new e55(wb4Var3.b, iArr2), Integer.valueOf(wb4Var3.a));
    }

    @Override // defpackage.eu7
    public final void a(k20 k20Var) {
        boolean z;
        synchronized (this.c) {
            z = !this.i.equals(k20Var);
            this.i = k20Var;
        }
        if (z) {
            g();
        }
    }

    @Override // defpackage.eu7
    public final void b(mpe mpeVar) {
        if (mpeVar instanceof nb4) {
            k((nb4) mpeVar);
        }
        lb4 lb4Var = new lb4(f());
        lb4Var.d(mpeVar);
        k(new nb4(lb4Var));
    }

    public final nb4 f() {
        nb4 nb4Var;
        synchronized (this.c) {
            nb4Var = this.g;
        }
        return nb4Var;
    }

    public final void g() {
        boolean z;
        npe npeVar;
        e06 e06Var;
        synchronized (this.c) {
            try {
                z = this.g.s0 && !this.f && oze.a >= 32 && (e06Var = this.h) != null && e06Var.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z || (npeVar = this.a) == null) {
            return;
        }
        ((z45) npeVar).w0.f(10);
    }

    public final void k(nb4 nb4Var) {
        boolean z;
        nb4Var.getClass();
        synchronized (this.c) {
            z = !this.g.equals(nb4Var);
            this.g = nb4Var;
        }
        if (z) {
            if (nb4Var.s0 && this.d == null) {
                ez3.j0("Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            npe npeVar = this.a;
            if (npeVar != null) {
                ((z45) npeVar).w0.f(10);
            }
        }
    }

    public bc4(Context context, om3 om3Var) {
        String str = nb4.z0;
        nb4 nb4Var = new nb4(new lb4(context));
        this.c = new Object();
        e06 e06Var = null;
        this.d = context != null ? context.getApplicationContext() : null;
        this.e = om3Var;
        this.g = nb4Var;
        this.i = k20.g;
        boolean z = context != null && oze.P(context);
        this.f = z;
        if (!z && context != null && oze.a >= 32) {
            AudioManager audioManager = (AudioManager) context.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
            if (audioManager != null) {
                Spatializer spatializer = audioManager.getSpatializer();
                e06Var = new e06();
                e06Var.b = spatializer;
                e06Var.a = spatializer.getImmersiveAudioLevel() != 0;
            }
            this.h = e06Var;
        }
        if (this.g.s0 && context == null) {
            ez3.j0("Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }
}
