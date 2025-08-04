package defpackage;

import java.util.Collections;

/* loaded from: classes2.dex */
public final class dye implements zxe {
    public final /* synthetic */ int a;
    public final Object b;

    public dye() {
        this.a = 0;
        this.b = Collections.synchronizedMap(new q16(1000));
    }

    @Override // defpackage.zxe
    public final v63 a(wve wveVar) {
        switch (this.a) {
            case 0:
                return new y63(0, new joc(this, 18, wveVar));
            default:
                return new w63(g(), 2, new bwe(wveVar, 4));
        }
    }

    @Override // defpackage.zxe
    public final v63 b(long j) {
        switch (this.a) {
            case 0:
                return new y63(0, new joc(this, 19, new f00(j, 28)));
            default:
                return new w63(g(), 2, new f00(j, 29));
        }
    }

    @Override // defpackage.zxe
    public final v63 c(fwe fweVar) {
        switch (this.a) {
            case 0:
                return new y63(0, new cye(this, fweVar));
            default:
                return new w63(g(), 2, new dwe(fweVar, 3));
        }
    }

    @Override // defpackage.zxe
    public final v63 clear() {
        switch (this.a) {
            case 0:
                return new y63(0, new xle(8, this));
            default:
                return new w63(g(), 2, new are(15));
        }
    }

    @Override // defpackage.zxe
    public final ax7 d(fwe fweVar) {
        switch (this.a) {
            case 0:
                return new fx7(new cye(this, fweVar));
            default:
                return new nx7(new jx7(g(), 2, new dwe(fweVar, 2)), new are(16), 1);
        }
    }

    @Override // defpackage.zxe
    public final v63 e(String str) {
        switch (this.a) {
            case 0:
                return new y63(0, new joc(this, 19, new q52(str, 9)));
            default:
                return new w63(g(), 2, new q52(str, 10));
        }
    }

    @Override // defpackage.zxe
    public final ax7 f() {
        int i = 3;
        int i2 = 2;
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                rxe rxeVar = rxe.UNKNOWN;
                return new jx7(new au9(new lx7(new jx7(g(), i2, new xle()), new dd9(i), 0), new are(16), i).v(), i2, new are(17));
        }
    }

    public phd g() {
        return ((bec) this.b).n().h(new are(18));
    }

    public dye(bec becVar) {
        this.a = 1;
        this.b = becVar;
    }
}
