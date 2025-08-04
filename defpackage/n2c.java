package defpackage;

import java.util.List;
import java.util.Locale;

/* loaded from: classes2.dex */
public final class n2c {
    public final bec a;
    public final f03 b;

    public n2c(bec becVar, f03 f03Var) {
        this.a = becVar;
        this.b = f03Var;
    }

    public static ox7 d(b2c b2cVar, f2c f2cVar) {
        long j = f2cVar.b;
        r2c r2cVar = f2cVar.a;
        if (j > 0) {
            b2cVar.getClass();
            pec pecVarA = pec.a(2, "SELECT * FROM recent WHERE recent_type=? AND server_id=?");
            pecVarA.j(1, r2cVar.a);
            pecVarA.j(2, j);
            return new ox7(new z1c(b2cVar, pecVarA, 3));
        }
        int iOrdinal = r2cVar.ordinal();
        int i = r2cVar.a;
        if (iOrdinal == 1) {
            b2cVar.getClass();
            pec pecVarA2 = pec.a(2, "SELECT * FROM recent WHERE recent_type=? AND emoji=?");
            pecVarA2.j(1, i);
            String str = ((vu4) f2cVar).c;
            if (str == null) {
                pecVarA2.W(2);
            } else {
                pecVarA2.f(2, str);
            }
            return new ox7(new z1c(b2cVar, pecVarA2, 1));
        }
        if (iOrdinal == 2) {
            b2cVar.getClass();
            pec pecVarA3 = pec.a(2, "SELECT * FROM recent WHERE recent_type=? AND sticker_id=?");
            pecVarA3.j(1, i);
            pecVarA3.j(2, ((utd) f2cVar).c);
            return new ox7(new z1c(b2cVar, pecVarA3, 0));
        }
        if (iOrdinal != 3) {
            Locale locale = Locale.ENGLISH;
            throw new IllegalStateException("Unexpected value: " + r2cVar);
        }
        long j2 = ((c96) f2cVar).c.w0;
        b2cVar.getClass();
        pec pecVarA4 = pec.a(2, "SELECT * FROM recent WHERE recent_type=? AND gif_id=?");
        pecVarA4.j(1, i);
        pecVarA4.j(2, j2);
        return new ox7(new z1c(b2cVar, pecVarA4, 2));
    }

    public final ms9 a(List list) {
        return new lx7(b(), new d52(21, list), 3).i(new d52(22, list), Integer.MAX_VALUE);
    }

    public final phd b() {
        return this.a.n().h(new lpa(13));
    }

    public final w63 c(List list) {
        return new w63(this.a.n(), 2, new m2c(this, list, 1));
    }
}
