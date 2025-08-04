package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.ColorDrawable;

/* loaded from: classes2.dex */
public final class zf6 extends ColorDrawable {
    public final /* synthetic */ i7c a;
    public final /* synthetic */ Path b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zf6(i7c i7cVar, Path path, int i) {
        super(i);
        this.a = i7cVar;
        this.b = path;
    }

    @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int iSave = canvas.save();
        if (this.a.a) {
            canvas.clipOutPath(this.b);
        }
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }
}
