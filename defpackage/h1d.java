package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class h1d extends e1d {
    public final /* synthetic */ int l = 0;
    public final String m;
    public boolean n;
    public final Object o;

    public h1d(long j, String str, boolean z, List list) {
        super(j);
        this.m = str;
        this.n = z;
        this.o = list;
    }

    @Override // defpackage.e1d
    public final f1d a() {
        switch (this.l) {
            case 0:
                return new i1d(this);
            default:
                return new j1d(this);
        }
    }

    public h1d(long j, String str, o10 o10Var) {
        super(j);
        this.m = str;
        this.o = o10Var;
    }
}
