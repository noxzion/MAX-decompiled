package defpackage;

import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes.dex */
public abstract class zy6 {
    public static final /* synthetic */ int a = 0;

    static {
        new rb9(0);
    }

    public static final rb9 a(int i, int i2, int i3) {
        rb9 rb9Var = new rb9();
        rb9Var.e(8192, i);
        rb9Var.e(4, i2);
        rb9Var.e(16384, i3);
        return rb9Var;
    }

    public static final rb9 b(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        rb9 rb9Var = new rb9();
        rb9Var.e(LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY, i);
        rb9Var.e(2048, i2);
        rb9Var.e(i3, i4);
        rb9Var.e(i5, i6);
        rb9Var.e(128, i7);
        return rb9Var;
    }
}
