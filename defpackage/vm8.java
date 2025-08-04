package defpackage;

import android.net.Uri;
import androidx.media3.exoplayer.source.MergingMediaSource$IllegalMergeException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.UUID;

/* loaded from: classes.dex */
public final class vm8 extends v83 {
    public static final l68 r;
    public final zh0[] k;
    public final vje[] l;
    public final ArrayList m;
    public final s59 n;
    public int o;
    public long[][] p;
    public MergingMediaSource$IllegalMergeException q;

    static {
        r58 r58Var = new r58();
        q44 q44Var = new q44();
        Collections.emptyList();
        e8c e8cVar = e8c.X;
        x58 x58Var = new x58();
        d68 d68Var = d68.d;
        oyb.k(((Uri) q44Var.e) == null || ((UUID) q44Var.d) != null);
        r = new l68("MergingMediaSource", r58Var.c(), null, x58Var.a(), z78.J, d68Var);
    }

    public vm8(zh0... zh0VarArr) {
        s59 s59Var = new s59();
        this.k = zh0VarArr;
        this.n = s59Var;
        this.m = new ArrayList(Arrays.asList(zh0VarArr));
        this.o = -1;
        this.l = new vje[zh0VarArr.length];
        this.p = new long[0][];
        new HashMap();
        ete.l(8, "expectedKeys");
        new fa9().e().g();
    }

    @Override // defpackage.zh0
    public final boolean a(l68 l68Var) {
        zh0[] zh0VarArr = this.k;
        return zh0VarArr.length > 0 && zh0VarArr[0].a(l68Var);
    }

    @Override // defpackage.zh0
    public final s88 c(se8 se8Var, l34 l34Var, long j) {
        zh0[] zh0VarArr = this.k;
        int length = zh0VarArr.length;
        s88[] s88VarArr = new s88[length];
        vje[] vjeVarArr = this.l;
        int iB = vjeVarArr[0].b(se8Var.a);
        for (int i = 0; i < length; i++) {
            s88VarArr[i] = zh0VarArr[i].c(se8Var.a(vjeVarArr[i].m(iB)), l34Var, j - this.p[iB][i]);
        }
        return new tm8(this.n, this.p[iB], s88VarArr);
    }

    @Override // defpackage.zh0
    public final l68 i() {
        zh0[] zh0VarArr = this.k;
        return zh0VarArr.length > 0 ? zh0VarArr[0].i() : r;
    }

    @Override // defpackage.v83, defpackage.zh0
    public final void k() throws MergingMediaSource$IllegalMergeException {
        MergingMediaSource$IllegalMergeException mergingMediaSource$IllegalMergeException = this.q;
        if (mergingMediaSource$IllegalMergeException != null) {
            throw mergingMediaSource$IllegalMergeException;
        }
        super.k();
    }

    @Override // defpackage.zh0
    public final void m(cqe cqeVar) {
        this.j = cqeVar;
        this.i = oze.o(null);
        int i = 0;
        while (true) {
            zh0[] zh0VarArr = this.k;
            if (i >= zh0VarArr.length) {
                return;
            }
            y(Integer.valueOf(i), zh0VarArr[i]);
            i++;
        }
    }

    @Override // defpackage.zh0
    public final void o(s88 s88Var) {
        tm8 tm8Var = (tm8) s88Var;
        int i = 0;
        while (true) {
            zh0[] zh0VarArr = this.k;
            if (i >= zh0VarArr.length) {
                return;
            }
            zh0 zh0Var = zh0VarArr[i];
            s88 s88Var2 = tm8Var.a[i];
            if (s88Var2 instanceof dje) {
                s88Var2 = ((dje) s88Var2).a;
            }
            zh0Var.o(s88Var2);
            i++;
        }
    }

    @Override // defpackage.v83, defpackage.zh0
    public final void q() {
        super.q();
        Arrays.fill(this.l, (Object) null);
        this.o = -1;
        this.q = null;
        ArrayList arrayList = this.m;
        arrayList.clear();
        Collections.addAll(arrayList, this.k);
    }

    @Override // defpackage.zh0
    public final void t(l68 l68Var) {
        this.k[0].t(l68Var);
    }

    @Override // defpackage.v83
    public final se8 u(Object obj, se8 se8Var) {
        if (((Integer) obj).intValue() == 0) {
            return se8Var;
        }
        return null;
    }

    @Override // defpackage.v83
    public final void x(Object obj, zh0 zh0Var, vje vjeVar) {
        Integer num = (Integer) obj;
        if (this.q != null) {
            return;
        }
        if (this.o == -1) {
            this.o = vjeVar.i();
        } else if (vjeVar.i() != this.o) {
            this.q = new MergingMediaSource$IllegalMergeException();
            return;
        }
        int length = this.p.length;
        vje[] vjeVarArr = this.l;
        if (length == 0) {
            this.p = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.o, vjeVarArr.length);
        }
        ArrayList arrayList = this.m;
        arrayList.remove(zh0Var);
        vjeVarArr[num.intValue()] = vjeVar;
        if (arrayList.isEmpty()) {
            n(vjeVarArr[0]);
        }
    }
}
