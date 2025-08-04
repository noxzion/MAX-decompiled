package defpackage;

import android.view.View;
import one.me.chatscreen.mediabar.MediaBarWidget;

/* loaded from: classes.dex */
public final class d18 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MediaBarWidget b;

    public /* synthetic */ d18(MediaBarWidget mediaBarWidget, int i) {
        this.a = i;
        this.b = mediaBarWidget;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        MediaBarWidget mediaBarWidget = this.b;
        switch (this.a) {
            case 0:
                view.removeOnLayoutChangeListener(this);
                MediaBarWidget.n0(mediaBarWidget);
                break;
            default:
                view.removeOnLayoutChangeListener(this);
                k77[] k77VarArr = MediaBarWidget.h1;
                if (!mediaBarWidget.A0().s()) {
                    z0b z0bVarW0 = mediaBarWidget.w0();
                    int i9 = z0b.A0;
                    z0bVarW0.setHalfScreen(null);
                    break;
                } else {
                    mediaBarWidget.w0().k();
                    break;
                }
        }
    }
}
