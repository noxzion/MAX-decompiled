package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class w61 extends taf {
    public final grd A0;
    public final grd B0;
    public Long C0;
    public final rp1 X;
    public final t97 Y;
    public final t97 Z;
    public final g71 b;
    public final we1 c;
    public final j60 o;
    public final b2b w0;
    public final t97 x0;
    public final grd y0;
    public final grd z0;

    public w61(Context context, g71 g71Var, we1 we1Var) {
        nqc nqcVar = nqc.a;
        j60 j60Var = new j60(((lqc) ((f03) nqcVar.getAccessor().c(f03.class))).s());
        rp1 rp1Var = (rp1) nqcVar.getAccessor().c(rp1.class);
        t97 t97Var = mqc.i;
        t97 t97Var2 = mqc.j;
        b2b b2bVar = new b2b(new yha(context));
        r7e r7eVarD = c61.a.getAccessor().d(iq1.class);
        this.b = g71Var;
        this.c = we1Var;
        this.o = j60Var;
        this.X = rp1Var;
        this.Y = t97Var;
        this.Z = t97Var2;
        this.w0 = b2bVar;
        this.x0 = r7eVarD;
        grd grdVarA = hrd.a(qia.a);
        this.y0 = grdVarA;
        this.z0 = grdVarA;
        grd grdVarA2 = hrd.a(Boolean.FALSE);
        this.A0 = grdVarA2;
        this.B0 = grdVarA2;
        s();
        rp1Var.getClass();
        rp1Var.g(new pp1(rp1Var, 5));
    }

    public final wg6 q(long j) {
        eh6 eh6Var;
        ria riaVar = (ria) this.y0.getValue();
        if (!(riaVar instanceof pia) || (eh6Var = (eh6) ((pia) riaVar).a.get(Long.valueOf(j))) == null) {
            return null;
        }
        return eh6Var.z0;
    }

    public final boolean r() {
        j60 j60Var = this.o;
        lk9 lk9Var = g71.b;
        g71 g71Var = this.b;
        lk9Var.getClass();
        if (!((ArrayList) (g71Var == g71.o ? j60Var.X : j60Var.o)).isEmpty()) {
            rp1 rp1Var = this.X;
            if (rp1Var.c == null || rp1Var.c.o || !rp1Var.b) {
                return true;
            }
        }
        return false;
    }

    public final void s() {
        udd.q("CallHistoryPageViewModel", "register load history callbacks for type=" + this.b);
        rp1 rp1Var = this.X;
        rp1Var.getClass();
        rp1Var.D0.b(new pp1(rp1Var, 3));
        rp1Var.Y.add(this);
        t();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0305 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01cd  */
    /* JADX WARN: Type inference failed for: r12v21, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v39, types: [android.text.SpannableString] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t() {
        /*
            Method dump skipped, instructions count: 1393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w61.t():void");
    }
}
