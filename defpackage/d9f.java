package defpackage;

import android.content.Context;
import android.view.TextureView;

/* loaded from: classes2.dex */
public final class d9f extends TextureView {
    public final /* synthetic */ f9f a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d9f(f9f f9fVar, Context context) {
        super(context);
        this.a = f9fVar;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b9f b9fVar = this.a.w0;
        if (b9fVar != null) {
            b9fVar.onSurfaceTextureDestroyed(getSurfaceTexture());
        }
    }
}
