package defpackage;

import java.util.List;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class wr4 {
    public final to8 a;
    public final t52 b;
    public final n1b c;
    public final tt0 d;
    public final f03 e;

    public wr4(to8 to8Var, t52 t52Var, n1b n1bVar, tt0 tt0Var, f03 f03Var) {
        this.a = to8Var;
        this.b = t52Var;
        this.c = n1bVar;
        this.d = tt0Var;
        this.e = f03Var;
    }

    public final void a(final long j, long j2, final String str, final List list, final ls8 ls8Var, final List list2, final boolean z) {
        long j3;
        this.c.c.remove(Long.valueOf(j));
        final long jM = ((lqc) this.e).m();
        s16 s16Var = new s16() { // from class: vr4
            @Override // defpackage.s16
            public final Object invoke() {
                wr4 wr4Var = this.a;
                to8 to8Var = wr4Var.a;
                long j4 = jM;
                long j5 = j;
                to8Var.A(j5, j4);
                if (z) {
                    ((hz3) to8Var.a).c.n(j5, new d52(19, list2));
                }
                wr4Var.a.z(j5, str, list, wr4Var.b, ls8Var);
                return null;
            }
        };
        to8 to8Var = this.a;
        ((OneMeRoomDatabase) ((hz3) to8Var.a).c.a.m()).p(new wdc(1, s16Var));
        t52 t52Var = this.b;
        i22 i22VarB = t52Var.B(j2);
        if (i22VarB != null) {
            j3 = j;
            if (i22VarB.b.j == j3) {
                t52Var.k0(j2, to8Var.q(j3), true);
            }
        } else {
            j3 = j;
        }
        if (i22VarB != null && i22VarB.b.L == j3 && to8Var.q(j3) != null) {
            t52Var.o0(j2);
        }
        this.d.c(new ove(j2, j, 0));
    }
}
