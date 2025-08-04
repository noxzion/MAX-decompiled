package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class eb2 extends lbe {
    public int X;
    public long Y;
    public long Z;
    public ArrayList c;
    public int o;

    public eb2(ws8 ws8Var) {
        super(ws8Var);
        if (this.c == null) {
            this.c = new ArrayList();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -677145915:
                    if (str.equals("forward")) {
                        this.Y = ws8Var.w0();
                        return;
                    }
                    break;
                case -462094004:
                    if (str.equals("messages")) {
                        this.c = zy.e(ws8Var);
                        return;
                    }
                    break;
                case 111188:
                    if (str.equals("pos")) {
                        this.o = ws8Var.v0();
                        return;
                    }
                    break;
                case 110549828:
                    if (str.equals("total")) {
                        this.X = ws8Var.v0();
                        return;
                    }
                    break;
                case 2121976803:
                    if (str.equals("backward")) {
                        this.Z = ws8Var.w0();
                        return;
                    }
                    break;
            }
        }
        ws8Var.z();
    }

    public final List c() {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            arrayList = null;
        }
        return o23.s0(arrayList);
    }

    @Override // defpackage.eae
    public final String toString() {
        int size = c().size();
        int i = this.o;
        int i2 = this.X;
        long j = this.Y;
        long j2 = this.Z;
        StringBuilder sbI = rf0.i("{messages=", size, ", pos=", i, ", total=");
        sbI.append(i2);
        sbI.append(", forward=");
        sbI.append(j);
        sbI.append(", backward=");
        sbI.append(j2);
        sbI.append("}");
        return sbI.toString();
    }
}
