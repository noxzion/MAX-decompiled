package defpackage;

import android.graphics.drawable.Drawable;
import java.io.Closeable;
import java.io.IOException;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class r54 extends s54 implements f13, mhe {
    public final zqd X;
    public boolean Y;
    public final ContextScope Z;
    public Drawable o;

    public r54(Drawable drawable, t0c t0cVar, zr7 zr7Var) {
        this.o = drawable;
        this.X = t0cVar;
        ContextScope contextScopeA = n1g.a(zr7Var);
        this.Z = contextScopeA;
        ez3.N(new ck5(t0cVar, new hp0(2, this, r54.class, "onThemeChanged", "onThemeChanged(Lone/me/sdk/design/OneMeTheme;)V", 4, 15), 5), contextScopeA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.f13
    public final Drawable J() {
        Drawable drawable = this.o;
        if (drawable == null) {
            return null;
        }
        Drawable drawableMutate = drawable.mutate();
        if (drawableMutate != drawable) {
            drawableMutate.setBounds(drawable.getBounds());
        }
        if (drawableMutate instanceof mhe) {
            ((mhe) drawableMutate).onThemeChanged((pda) this.X.getValue());
        }
        return drawableMutate;
    }

    @Override // defpackage.b13, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        n1g.c(this.Z, null);
        Object obj = this.o;
        Closeable closeable = obj instanceof Closeable ? (Closeable) obj : null;
        if (closeable != null) {
            closeable.close();
        }
        this.o = null;
        this.Y = true;
    }

    @Override // defpackage.b13, defpackage.oq6
    public final int getHeight() {
        Drawable drawable = this.o;
        if (drawable != null) {
            Integer numValueOf = Integer.valueOf(drawable.getIntrinsicHeight());
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
        }
        return 0;
    }

    @Override // defpackage.b13
    public final int getSizeInBytes() {
        return getHeight() * getWidth() * 4;
    }

    @Override // defpackage.b13, defpackage.oq6
    public final int getWidth() {
        Drawable drawable = this.o;
        if (drawable != null) {
            Integer numValueOf = Integer.valueOf(drawable.getIntrinsicWidth());
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
        }
        return 0;
    }

    @Override // defpackage.b13
    public final boolean isClosed() {
        return this.Y;
    }

    @Override // defpackage.zg0, defpackage.b13
    public final boolean isStateful() {
        Drawable drawable = this.o;
        if (drawable != null) {
            return drawable.isStateful();
        }
        return false;
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        Object obj = this.o;
        mhe mheVar = obj instanceof mhe ? (mhe) obj : null;
        if (mheVar != null) {
            mheVar.onThemeChanged(pdaVar);
        }
    }
}
