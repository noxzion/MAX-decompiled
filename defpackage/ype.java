package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class ype implements fu3 {
    public static final s59 c = new s59();
    public final fr3 a;
    public final AtomicInteger b = new AtomicInteger(0);

    public ype(fr3 fr3Var) {
        this.a = fr3Var;
    }

    @Override // defpackage.hu3
    public final Object fold(Object obj, i26 i26Var) {
        return i26Var.invoke(obj, this);
    }

    @Override // defpackage.hu3
    public final fu3 get(gu3 gu3Var) {
        return urd.r(this, gu3Var);
    }

    @Override // defpackage.fu3
    public final gu3 getKey() {
        return c;
    }

    @Override // defpackage.hu3
    public final hu3 minusKey(gu3 gu3Var) {
        return urd.z(this, gu3Var);
    }

    @Override // defpackage.hu3
    public final hu3 plus(hu3 hu3Var) {
        return hhd.I(this, hu3Var);
    }
}
