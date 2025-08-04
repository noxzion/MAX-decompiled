package defpackage;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class fw2 extends sf0 {
    public final String a;
    public final s16 b;
    public final yz c = new yz(15);
    public final l d = new l(29, this);

    public fw2(String str, s16 s16Var) {
        this.a = str;
        this.b = s16Var;
    }

    @Override // defpackage.sf0
    public final Comparator a() {
        return this.c;
    }

    @Override // defpackage.sf0
    public final u16 b() {
        return this.d;
    }

    @Override // defpackage.sf0
    public final s16 c() {
        return this.b;
    }
}
