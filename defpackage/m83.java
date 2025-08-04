package defpackage;

/* loaded from: classes.dex */
public final class m83 extends xp0 {
    public final r57 c;
    public int o;

    public m83(og0 og0Var, r57 r57Var) {
        super(og0Var);
        this.c = r57Var;
    }

    @Override // defpackage.xp0
    public final void j() {
        this.a = true;
        this.o++;
    }

    @Override // defpackage.xp0
    public final void o() {
        this.a = false;
        v("\n");
        int i = this.o;
        for (int i2 = 0; i2 < i; i2++) {
            v(this.c.a.g);
        }
    }

    @Override // defpackage.xp0
    public final void q() {
        if (this.a) {
            this.a = false;
        } else {
            o();
        }
    }

    @Override // defpackage.xp0
    public final void y() {
        u(' ');
    }

    @Override // defpackage.xp0
    public final void z() {
        this.o--;
    }
}
