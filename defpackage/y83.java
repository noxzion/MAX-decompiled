package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class y83 implements kyc {
    public final e8c a;
    public long b;

    public y83(List list, List list2) {
        ts6 ts6VarI = ws6.i();
        oyb.d(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            ts6VarI.a(new x83((kyc) list.get(i), (List) list2.get(i)));
        }
        this.a = ts6VarI.j();
        this.b = -9223372036854775807L;
    }

    @Override // defpackage.kyc
    public final boolean b() {
        int i = 0;
        while (true) {
            e8c e8cVar = this.a;
            if (i >= e8cVar.size()) {
                return false;
            }
            if (((x83) e8cVar.get(i)).b()) {
                return true;
            }
            i++;
        }
    }

    @Override // defpackage.kyc
    public final long f() {
        int i = 0;
        long jMin = Long.MAX_VALUE;
        while (true) {
            e8c e8cVar = this.a;
            if (i >= e8cVar.size()) {
                break;
            }
            long jF = ((x83) e8cVar.get(i)).f();
            if (jF != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jF);
            }
            i++;
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // defpackage.kyc
    public final boolean m(qj7 qj7Var) {
        boolean zM;
        boolean z = false;
        do {
            long jF = f();
            if (jF == Long.MIN_VALUE) {
                break;
            }
            int i = 0;
            zM = false;
            while (true) {
                e8c e8cVar = this.a;
                if (i >= e8cVar.size()) {
                    break;
                }
                long jF2 = ((x83) e8cVar.get(i)).f();
                boolean z2 = jF2 != Long.MIN_VALUE && jF2 <= qj7Var.a;
                if (jF2 == jF || z2) {
                    zM |= ((x83) e8cVar.get(i)).m(qj7Var);
                }
                i++;
            }
            z |= zM;
        } while (zM);
        return z;
    }

    @Override // defpackage.kyc
    public final long r() {
        int i = 0;
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        while (true) {
            e8c e8cVar = this.a;
            if (i >= e8cVar.size()) {
                break;
            }
            x83 x83Var = (x83) e8cVar.get(i);
            long jR = x83Var.r();
            if ((x83Var.a().contains(1) || x83Var.a().contains(2) || x83Var.a().contains(4)) && jR != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jR);
            }
            if (jR != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jR);
            }
            i++;
        }
        if (jMin != Long.MAX_VALUE) {
            this.b = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j = this.b;
        return j != -9223372036854775807L ? j : jMin2;
    }

    @Override // defpackage.kyc
    public final void u(long j) {
        int i = 0;
        while (true) {
            e8c e8cVar = this.a;
            if (i >= e8cVar.size()) {
                return;
            }
            ((x83) e8cVar.get(i)).u(j);
            i++;
        }
    }
}
