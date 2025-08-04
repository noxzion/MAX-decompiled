package defpackage;

import java.io.Serializable;

/* loaded from: classes2.dex */
public final class qn3 extends lbe implements Serializable {
    public int c;
    public String o;

    public qn3(ws8 ws8Var) {
        super(ws8Var);
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        int i;
        str.getClass();
        if (!str.equals("verifyResult")) {
            if (str.equals("name")) {
                this.o = jjd.M(ws8Var);
                return;
            } else {
                ws8Var.z();
                return;
            }
        }
        String strM = jjd.M(ws8Var);
        if (strM == null) {
            throw new NullPointerException("Name is null");
        }
        if (strM.equals("GOOD")) {
            i = 1;
        } else if (strM.equals("BAD")) {
            i = 2;
        } else {
            if (!strM.equals("UNDEFINED")) {
                throw new IllegalArgumentException("No enum constant ru.ok.tamtam.api.commands.ContactVerifyCmd.VerifyResult.".concat(strM));
            }
            i = 3;
        }
        this.c = i;
    }

    @Override // defpackage.eae
    public final String toString() {
        int i = this.c;
        String str = this.o;
        StringBuilder sb = new StringBuilder("{verifyResult=");
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "UNDEFINED" : "BAD" : "GOOD");
        sb.append(", name='");
        sb.append(str);
        sb.append("'}");
        return sb.toString();
    }
}
