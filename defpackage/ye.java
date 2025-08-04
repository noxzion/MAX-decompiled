package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.facebook.animated.gif.GifImage;
import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import com.facebook.fresco.middleware.HasExtraData;
import com.facebook.imagepipeline.decoder.DecodeException;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;

/* loaded from: classes.dex */
public final class ye implements iq6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ye(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.iq6
    public final b13 a(ax4 ax4Var, int i, tjb tjbVar, gq6 gq6Var) {
        ColorSpace colorSpace;
        b13 b13VarA;
        switch (this.a) {
            case 0:
                AnimatedFactoryV2Impl animatedFactoryV2Impl = (AnimatedFactoryV2Impl) this.b;
                if (animatedFactoryV2Impl.e == null) {
                    animatedFactoryV2Impl.e = new df();
                }
                df dfVar = animatedFactoryV2Impl.e;
                Bitmap.Config config = gq6Var.b;
                dfVar.getClass();
                if (df.a == null) {
                    throw new UnsupportedOperationException("To encode animated gif please add the dependency to the animated-gif module");
                }
                e13 e13VarO = e13.o(ax4Var.a);
                e13VarO.getClass();
                try {
                    jl8 jl8Var = (jl8) e13VarO.e0();
                    z03 z03VarA = df.a(ax4Var.z0, gq6Var, jl8Var.r() != null ? GifImage.a(jl8Var.r(), gq6Var) : GifImage.b(jl8Var.n(), jl8Var.U(), gq6Var));
                    e13.S(e13VarO);
                    return z03VarA;
                } catch (Throwable th) {
                    e13.S(e13VarO);
                    throw th;
                }
            default:
                ax4Var.n0();
                lq6 lq6Var = ax4Var.c;
                m84 m84Var = (m84) this.b;
                m84Var.getClass();
                Boolean bool = Boolean.FALSE;
                if (bool.booleanValue()) {
                    gq6Var.getClass();
                    ax4Var.n0();
                    colorSpace = ax4Var.y0;
                } else {
                    gq6Var.getClass();
                    colorSpace = null;
                }
                if (lq6Var == o84.a) {
                    e13 e13VarE = m84Var.c.e(ax4Var, gq6Var.a, i, colorSpace);
                    try {
                        e13VarE.getClass();
                        ax4Var.n0();
                        int i2 = ax4Var.o;
                        ax4Var.n0();
                        CloseableStaticBitmap closeableStaticBitmapOf = CloseableStaticBitmap.of(e13VarE, tjbVar, i2, ax4Var.X);
                        closeableStaticBitmapOf.putExtra(HasExtraData.KEY_IS_ROUNDED, bool);
                        return closeableStaticBitmapOf;
                    } finally {
                        e13.S(e13VarE);
                    }
                }
                if (lq6Var == o84.c) {
                    ax4Var.n0();
                    if (ax4Var.Y != -1) {
                        ax4Var.n0();
                        if (ax4Var.Z != -1) {
                            gq6Var.getClass();
                            iq6 iq6Var = m84Var.a;
                            b13VarA = iq6Var != null ? iq6Var.a(ax4Var, i, tjbVar, gq6Var) : m84Var.b(ax4Var, gq6Var);
                        }
                    }
                    throw new DecodeException("image width or height is incorrect", ax4Var);
                }
                if (lq6Var != o84.j) {
                    if (lq6Var == o84.m) {
                        return null;
                    }
                    if (lq6Var != lq6.c) {
                        return m84Var.b(ax4Var, gq6Var);
                    }
                    throw new DecodeException("unknown image format", ax4Var);
                }
                gq6Var.getClass();
                iq6 iq6Var2 = m84Var.b;
                b13VarA = iq6Var2 != null ? iq6Var2.a(ax4Var, i, tjbVar, gq6Var) : m84Var.b(ax4Var, gq6Var);
                return b13VarA;
        }
    }
}
