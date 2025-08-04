package defpackage;

import android.graphics.Picture;
import android.text.Layout;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ia6 extends l5e implements i26 {
    public final /* synthetic */ Layout X;
    public final /* synthetic */ ja6 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia6(Layout layout, ja6 ja6Var, Continuation continuation) {
        super(2, continuation);
        this.X = layout;
        this.Y = ja6Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ia6 ia6Var = (ia6) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ia6Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ia6(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Layout layout = this.X;
        wx3.H(obj);
        p0b p0bVar = ja6.c;
        Picture picture = (Picture) p0bVar.h();
        if (picture == null) {
            picture = new Picture();
        }
        try {
            try {
                layout.draw(picture.beginRecording(layout.getWidth(), layout.getHeight()));
                picture.endRecording();
                p0bVar.g(picture);
            } catch (Throwable th) {
                picture.endRecording();
                throw th;
            }
        } catch (Throwable th2) {
            udd.s(this.Y.b, "fail to warm layout", th2);
        }
        return jue.a;
    }
}
