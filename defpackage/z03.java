package defpackage;

import com.facebook.animated.gif.GifImage;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class z03 extends s54 {
    public boolean X;
    public stf o;

    @Override // defpackage.b13, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            try {
                stf stfVar = this.o;
                if (stfVar == null) {
                    return;
                }
                this.o = null;
                synchronized (stfVar) {
                    e13.S((e13) stfVar.c);
                    stfVar.c = null;
                    e13.U((ArrayList) stfVar.o);
                    stfVar.o = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.b13, defpackage.oq6
    public final synchronized int getHeight() {
        stf stfVar;
        stfVar = this.o;
        return stfVar == null ? 0 : ((GifImage) stfVar.a).h();
    }

    @Override // defpackage.b13
    public final synchronized int getSizeInBytes() {
        stf stfVar;
        stfVar = this.o;
        return stfVar == null ? 0 : ((GifImage) stfVar.a).j();
    }

    @Override // defpackage.b13, defpackage.oq6
    public final synchronized int getWidth() {
        stf stfVar;
        stfVar = this.o;
        return stfVar == null ? 0 : ((GifImage) stfVar.a).k();
    }

    @Override // defpackage.b13
    public final synchronized boolean isClosed() {
        return this.o == null;
    }

    @Override // defpackage.zg0, defpackage.b13
    public final boolean isStateful() {
        return this.X;
    }
}
