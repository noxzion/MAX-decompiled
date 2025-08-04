package defpackage;

import android.util.SparseArray;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class ii5 implements sm0, xde {
    public static final ii5 c = new ii5(0, 1);
    public static final ii5 d = new ii5(0, 2);
    public static final ii5 e;
    public static final ii5 f;
    public static final ii5 g;
    public final /* synthetic */ int a;
    public int b;

    static {
        int i = 3;
        e = new ii5(0, i);
        f = new ii5(1, i);
        g = new ii5(2, i);
    }

    public /* synthetic */ ii5(int i) {
        this.a = i;
    }

    public int a(int i) {
        int i2 = this.b;
        int i3 = i % i2;
        Integer numValueOf = Integer.valueOf(i3);
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i2 + i3;
    }

    public boolean b(int i) {
        int i2 = this.b;
        return i2 != 0 && (i2 & i) == i;
    }

    @Override // defpackage.sm0
    public void n() {
    }

    @Override // defpackage.sm0
    public void o(j54 j54Var, rm0 rm0Var, vf vfVar, int i, s16 s16Var) {
        int i2 = this.b;
        int i3 = 1;
        if (1 <= i2) {
            while (true) {
                int iC = (i + i3) % vfVar.c();
                if (m75.a.i(2)) {
                    m75.e(ii5.class, "Preparing frame %d, last drawn: %d", Integer.valueOf(iC), Integer.valueOf(i));
                }
                int iHashCode = (vfVar.hashCode() * 31) + iC;
                synchronized (((SparseArray) j54Var.X)) {
                    if (((SparseArray) j54Var.X).get(iHashCode) != null) {
                        m75.d(j54.class, Integer.valueOf(iC), "Already scheduled decode job for frame %d");
                    } else if (rm0Var.p(iC)) {
                        m75.d(j54.class, Integer.valueOf(iC), "Frame %d is cached already.");
                    } else {
                        i54 i54Var = new i54(j54Var, vfVar, rm0Var, iC, iHashCode);
                        ((SparseArray) j54Var.X).put(iHashCode, i54Var);
                        ((ExecutorService) j54Var.o).execute(i54Var);
                    }
                }
                if (i3 == i2) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        if (s16Var != null) {
            s16Var.invoke();
        }
    }

    @Override // defpackage.sm0
    public e13 p(int i, int i2, int i3) {
        return null;
    }

    @Override // defpackage.sm0
    public void q() {
    }

    @Override // defpackage.sm0
    public void r(int i, int i2) {
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return "Restrictions{restrictions=" + this.b + ", cannotInvite=" + b(1) + ", cannotModifyIcon=" + b(2) + ", cannotModifyTitle=" + b(4) + ", cannotLeave=" + b(8) + ", cannotPin=" + b(16) + ", cannotLiveLocation=" + b(32) + ", cannotInput=" + b(64) + ", cannotStopBot=" + b(128) + ", cannotComplain=" + b(256) + '}';
            case 3:
                return wn6.j(new StringBuilder("{value="), this.b, "}");
            case 7:
                return String.format(null, "Status: %d", Arrays.copyOf(new Object[]{Integer.valueOf(this.b)}, 1));
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ii5(int i, int i2) {
        this.a = i2;
        this.b = i;
    }
}
