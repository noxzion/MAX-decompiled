package defpackage;

import java.io.PrintStream;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public final class p83 extends gt0 {
    public final /* synthetic */ int h;
    public final Object i;

    public /* synthetic */ p83(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    @Override // defpackage.gt0
    public final gt0 c(Object obj) {
        switch (this.h) {
            case 0:
                ((PrintStream) this.i).print(obj);
                break;
            default:
                ((PrintWriter) this.i).print(obj);
                break;
        }
        return this;
    }
}
