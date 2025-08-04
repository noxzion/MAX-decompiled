package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class dga implements pg7 {
    public static final dga o = new dga(hw4.a, 0, 1);
    public final int a;
    public final int b;
    public final List c;

    public dga(List list, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        dga dgaVar = (dga) obj;
        if (this.a != dgaVar.a || this.b != dgaVar.b) {
            return false;
        }
        List list = this.c;
        int size = list.size();
        List list2 = dgaVar.c;
        if (size != list2.size()) {
            return false;
        }
        ArrayList arrayListY0 = o23.y0(list, list2);
        if (!arrayListY0.isEmpty()) {
            Iterator it = arrayListY0.iterator();
            while (it.hasNext()) {
                wia wiaVar = (wia) it.next();
                if (!hhd.f((v91) wiaVar.a, (v91) wiaVar.b)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        dga dgaVar = (dga) pg7Var;
        return dgaVar.b == this.b && dgaVar.a == this.a;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.a;
    }

    public final int hashCode() {
        return this.c.hashCode() + us8.h(this.b, this.a * 31, 31);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return 1;
    }

    @Override // defpackage.pg7
    public final Object n(Object obj) {
        dga dgaVar = (dga) ((pg7) obj);
        return equals(dgaVar) ? hw4.a : Collections.singletonList(new cga(dgaVar));
    }

    @Override // defpackage.pg7
    public final boolean t(Object obj) {
        pg7 pg7Var = (pg7) obj;
        return pg7Var.equals(this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OpponentsPageState(pagePosition=");
        sb.append(this.a);
        sb.append(", pageType=");
        int i = this.b;
        sb.append(i != 1 ? i != 2 ? "null" : "SCREEN_SHARING" : "DEFAULT");
        sb.append(", opponents=");
        return hr1.i(sb, this.c, ")");
    }
}
