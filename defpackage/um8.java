package defpackage;

import com.google.android.exoplayer2.source.MergingMediaSource$IllegalMergeException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class um8 extends u83 {
    public static final j68 r;
    public final yh0[] k;
    public final uje[] l;
    public final ArrayList m;
    public final lu7 n;
    public int o;
    public long[][] p;
    public MergingMediaSource$IllegalMergeException q;

    static {
        r58 r58Var = new r58();
        po5 po5Var = ws6.b;
        e8c e8cVar = e8c.X;
        Collections.emptyList();
        e8c e8cVar2 = e8c.X;
        r = new j68("MergingMediaSource", new u58(r58Var), null, new y58(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f), y78.W0);
    }

    public um8(yh0... yh0VarArr) {
        lu7 lu7Var = new lu7();
        this.k = yh0VarArr;
        this.n = lu7Var;
        this.m = new ArrayList(Arrays.asList(yh0VarArr));
        this.o = -1;
        this.l = new uje[yh0VarArr.length];
        this.p = new long[0][];
        new HashMap();
        ete.l(8, "expectedKeys");
        new fa9().e().g();
    }

    @Override // defpackage.yh0
    public final r88 a(re8 re8Var, l34 l34Var, long j) {
        yh0[] yh0VarArr = this.k;
        int length = yh0VarArr.length;
        r88[] r88VarArr = new r88[length];
        uje[] ujeVarArr = this.l;
        int iB = ujeVarArr[0].b(re8Var.a);
        for (int i = 0; i < length; i++) {
            r88VarArr[i] = yh0VarArr[i].a(re8Var.b(ujeVarArr[i].m(iB)), l34Var, j - this.p[iB][i]);
        }
        return new sm8(this.n, this.p[iB], r88VarArr);
    }

    @Override // defpackage.yh0
    public final j68 f() {
        yh0[] yh0VarArr = this.k;
        return yh0VarArr.length > 0 ? yh0VarArr[0].f() : r;
    }

    @Override // defpackage.u83, defpackage.yh0
    public final void g() throws MergingMediaSource$IllegalMergeException {
        MergingMediaSource$IllegalMergeException mergingMediaSource$IllegalMergeException = this.q;
        if (mergingMediaSource$IllegalMergeException != null) {
            throw mergingMediaSource$IllegalMergeException;
        }
        super.g();
    }

    @Override // defpackage.yh0
    public final void i(bqe bqeVar) {
        this.j = bqeVar;
        this.i = mze.m(null);
        int i = 0;
        while (true) {
            yh0[] yh0VarArr = this.k;
            if (i >= yh0VarArr.length) {
                return;
            }
            r(Integer.valueOf(i), yh0VarArr[i]);
            i++;
        }
    }

    @Override // defpackage.yh0
    public final void k(r88 r88Var) {
        sm8 sm8Var = (sm8) r88Var;
        int i = 0;
        while (true) {
            yh0[] yh0VarArr = this.k;
            if (i >= yh0VarArr.length) {
                return;
            }
            yh0 yh0Var = yh0VarArr[i];
            r88 r88Var2 = sm8Var.a[i];
            if (r88Var2 instanceof qm8) {
                r88Var2 = ((qm8) r88Var2).a;
            }
            yh0Var.k(r88Var2);
            i++;
        }
    }

    @Override // defpackage.u83, defpackage.yh0
    public final void m() {
        super.m();
        Arrays.fill(this.l, (Object) null);
        this.o = -1;
        this.q = null;
        ArrayList arrayList = this.m;
        arrayList.clear();
        Collections.addAll(arrayList, this.k);
    }

    @Override // defpackage.u83
    public final re8 p(Object obj, re8 re8Var) {
        if (((Integer) obj).intValue() == 0) {
            return re8Var;
        }
        return null;
    }

    @Override // defpackage.u83
    public final void q(Integer num, yh0 yh0Var, uje ujeVar) {
        if (this.q != null) {
            return;
        }
        if (this.o == -1) {
            this.o = ujeVar.i();
        } else if (ujeVar.i() != this.o) {
            this.q = new MergingMediaSource$IllegalMergeException();
            return;
        }
        int length = this.p.length;
        uje[] ujeVarArr = this.l;
        if (length == 0) {
            this.p = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.o, ujeVarArr.length);
        }
        ArrayList arrayList = this.m;
        arrayList.remove(yh0Var);
        ujeVarArr[num.intValue()] = ujeVar;
        if (arrayList.isEmpty()) {
            j(ujeVarArr[0]);
        }
    }
}
