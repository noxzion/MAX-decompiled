package defpackage;

import java.util.function.Consumer;

/* loaded from: classes.dex */
public final /* synthetic */ class nl2 implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ u16 b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ nl2(z8 z8Var, int i) {
        this.a = i;
        this.b = (u16) z8Var;
    }

    @Override // java.util.function.Consumer
    public final /* synthetic */ void accept(Object obj) {
        switch (this.a) {
            case 0:
                this.b.invoke(obj);
                break;
            default:
                this.b.invoke(obj);
                break;
        }
    }
}
