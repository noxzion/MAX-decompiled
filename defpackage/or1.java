package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Pair;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class or1 implements fu1 {
    public final String a;
    public final et1 b;
    public final lv1 c;
    public zq1 e;
    public final nr1 h;
    public final xe6 j;
    public final ex k;
    public final Object d = new Object();
    public nr1 f = null;
    public nr1 g = null;
    public ArrayList i = null;

    public or1(ku1 ku1Var, String str) {
        str.getClass();
        this.a = str;
        et1 et1VarA = ku1Var.a(str);
        this.b = et1VarA;
        lv1 lv1Var = new lv1(7, false);
        lv1Var.b = this;
        this.c = lv1Var;
        xe6 xe6VarK = ct0.k(et1VarA);
        this.j = xe6VarK;
        this.k = new ex(str, xe6VarK);
        this.h = new nr1(new t80(5, null));
    }

    @Override // defpackage.fu1
    public final Set a() {
        return ((dr4) mod.y(this.b).b).a();
    }

    @Override // defpackage.fu1
    public final int b() {
        return l(0);
    }

    @Override // defpackage.fu1
    public final boolean c() {
        int[] iArr = (int[]) this.b.a(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES);
        if (iArr != null) {
            for (int i : iArr) {
                if (i == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.fu1
    public final String d() {
        return this.a;
    }

    @Override // defpackage.fu1
    public final yh7 e() {
        synchronized (this.d) {
            try {
                zq1 zq1Var = this.e;
                if (zq1Var == null) {
                    if (this.f == null) {
                        this.f = new nr1(0);
                    }
                    return this.f;
                }
                nr1 nr1Var = this.f;
                if (nr1Var != null) {
                    return nr1Var;
                }
                return zq1Var.j.b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.fu1
    public final int g() {
        Integer num = (Integer) this.b.a(CameraCharacteristics.LENS_FACING);
        e07.j("Unable to get the lens facing of the camera.", num != null);
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return 0;
        }
        if (iIntValue == 1) {
            return 1;
        }
        if (iIntValue == 2) {
            return 2;
        }
        throw new IllegalArgumentException(rf0.f(iIntValue, "The given lens facing integer: ", " can not be recognized."));
    }

    @Override // defpackage.fu1
    public final kje h() {
        Integer num = (Integer) this.b.a(CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE);
        num.getClass();
        return num.intValue() != 1 ? kje.a : kje.b;
    }

    @Override // defpackage.fu1
    public final String j() {
        Integer num = (Integer) this.b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        num.getClass();
        return num.intValue() == 2 ? "androidx.camera.camera2.legacy" : "androidx.camera.camera2";
    }

    @Override // defpackage.fu1
    public final List k(int i) {
        j8e j8eVarB = this.b.b();
        HashMap map = (HashMap) j8eVarB.o;
        Size[] sizeArr = null;
        if (!map.containsKey(Integer.valueOf(i))) {
            Size[] highResolutionOutputSizes = ((StreamConfigurationMap) ((fzd) j8eVarB.a).b).getHighResolutionOutputSizes(i);
            if (highResolutionOutputSizes != null && highResolutionOutputSizes.length > 0) {
                highResolutionOutputSizes = ((qe4) j8eVarB.b).p(highResolutionOutputSizes, i);
            }
            map.put(Integer.valueOf(i), highResolutionOutputSizes);
            if (highResolutionOutputSizes != null) {
                sizeArr = (Size[]) highResolutionOutputSizes.clone();
            }
        } else if (((Size[]) map.get(Integer.valueOf(i))) != null) {
            sizeArr = (Size[]) ((Size[]) map.get(Integer.valueOf(i))).clone();
        }
        return sizeArr != null ? Arrays.asList(sizeArr) : Collections.emptyList();
    }

    @Override // defpackage.fu1
    public final int l(int i) {
        Integer num = (Integer) this.b.a(CameraCharacteristics.SENSOR_ORIENTATION);
        num.getClass();
        return z3d.x(z3d.O(i), num.intValue(), 1 == g());
    }

    @Override // defpackage.fu1
    public final boolean m() {
        et1 et1Var = this.b;
        Objects.requireNonNull(et1Var);
        return pa2.w(new rgc(23, et1Var));
    }

    @Override // defpackage.fu1
    public final void n(mh4 mh4Var, wq1 wq1Var) {
        synchronized (this.d) {
            try {
                zq1 zq1Var = this.e;
                if (zq1Var != null) {
                    zq1Var.c.execute(new g5(zq1Var, mh4Var, wq1Var, 12));
                } else {
                    if (this.i == null) {
                        this.i = new ArrayList();
                    }
                    this.i.add(new Pair(wq1Var, mh4Var));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.fu1
    public final yx4 o() {
        return this.k;
    }

    @Override // defpackage.fu1
    public final xe6 p() {
        return this.j;
    }

    @Override // defpackage.fu1
    public final List q(int i) {
        Size[] sizeArrO = this.b.b().o(i);
        return sizeArrO != null ? Arrays.asList(sizeArrO) : Collections.emptyList();
    }

    @Override // defpackage.fu1
    public final yh7 r() {
        synchronized (this.d) {
            try {
                zq1 zq1Var = this.e;
                if (zq1Var != null) {
                    nr1 nr1Var = this.g;
                    if (nr1Var != null) {
                        return nr1Var;
                    }
                    return (vb9) zq1Var.i.X;
                }
                if (this.g == null) {
                    uvf uvfVarB = pd.b(this.b);
                    zvf zvfVar = new zvf(uvfVarB.b(), uvfVarB.c());
                    zvfVar.f(1.0f);
                    this.g = new nr1(r90.e(zvfVar));
                }
                return this.g;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.fu1
    public final void s(ps1 ps1Var) {
        synchronized (this.d) {
            try {
                zq1 zq1Var = this.e;
                if (zq1Var != null) {
                    zq1Var.c.execute(new c(zq1Var, 27, ps1Var));
                    return;
                }
                ArrayList arrayList = this.i;
                if (arrayList == null) {
                    return;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((Pair) it.next()).first == ps1Var) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void t(zq1 zq1Var) {
        synchronized (this.d) {
            try {
                this.e = zq1Var;
                nr1 nr1Var = this.g;
                if (nr1Var != null) {
                    nr1Var.m((vb9) zq1Var.i.X);
                }
                nr1 nr1Var2 = this.f;
                if (nr1Var2 != null) {
                    nr1Var2.m(this.e.j.b);
                }
                ArrayList arrayList = this.i;
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        zq1 zq1Var2 = this.e;
                        Executor executor = (Executor) pair.second;
                        ps1 ps1Var = (ps1) pair.first;
                        zq1Var2.getClass();
                        zq1Var2.c.execute(new g5(zq1Var2, executor, ps1Var, 12));
                    }
                    this.i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ((Integer) this.b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL)).getClass();
    }
}
