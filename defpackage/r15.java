package defpackage;

import java.io.Closeable;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class r15 extends ju3 implements Closeable, AutoCloseable {
    static {
        iu3 iu3Var = ju3.Key;
        if (iu3Var instanceof iu3) {
            gu3 gu3Var = iu3Var.b;
        }
    }

    public abstract Executor n();
}
