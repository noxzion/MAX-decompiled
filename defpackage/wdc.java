package defpackage;

import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final /* synthetic */ class wdc implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ s16 b;

    public /* synthetic */ wdc(int i, s16 s16Var) {
        this.a = i;
        this.b = s16Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
        }
        return this.b.invoke();
    }
}
