package defpackage;

import android.view.TextureView;
import ru.ok.messages.video.widgets.VideoView;

/* loaded from: classes2.dex */
public final class uce extends TextureView {
    public tce a;

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        a9f a9fVar;
        tce tceVar = this.a;
        if (tceVar != null && (a9fVar = ((VideoView) ((xle) tceVar).b).o) != null) {
            a9fVar.f1();
        }
        super.onDetachedFromWindow();
    }

    public void setListener(tce tceVar) {
        this.a = tceVar;
    }
}
