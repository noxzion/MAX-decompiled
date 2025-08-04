package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.mediapicker.MediaPickerScreen;
import one.me.mediapicker.permissions.MediaPickerPermissionWidget;
import one.me.sdk.gallery.MediaGalleryWidget;

/* loaded from: classes2.dex */
public final class g98 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MediaPickerScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g98(Continuation continuation, MediaPickerScreen mediaPickerScreen) {
        super(2, continuation);
        this.Y = mediaPickerScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        g98 g98Var = (g98) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        g98Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        g98 g98Var = new g98(continuation, this.Y);
        g98Var.X = obj;
        return g98Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        dq3 dq3Var = (dq3) this.X;
        boolean z = dq3Var instanceof aq3;
        MediaPickerScreen mediaPickerScreen = this.Y;
        if (z) {
            MediaPickerScreen.l0(mediaPickerScreen, false);
            nea neaVarN0 = mediaPickerScreen.n0();
            CharSequence charSequenceA = ((aq3) dq3Var).a.a(mediaPickerScreen.getContext());
            if (charSequenceA == null) {
                charSequenceA = "";
            }
            neaVarN0.setTitle(charSequenceA);
            ax2 ax2Var = (ax2) mediaPickerScreen.b.T0(mediaPickerScreen, MediaPickerScreen.F0[0]);
            if (!hhd.f(ax2Var.b(), "MEDIA_GALLERY_WIDGET_TAG")) {
                vgc vgcVar = new vgc(new MediaGalleryWidget(mediaPickerScreen.c, mediaPickerScreen.m0(), null), null, null, null, false, -1);
                vgcVar.d("MEDIA_GALLERY_WIDGET_TAG");
                ax2Var.a.R(vgcVar);
            }
        } else if (dq3Var instanceof bq3) {
            MediaPickerScreen.l0(mediaPickerScreen, true);
        } else {
            if (!(dq3Var instanceof cq3)) {
                throw new NoWhenBranchMatchedException();
            }
            MediaPickerScreen.l0(mediaPickerScreen, false);
            ax2 ax2Var2 = (ax2) mediaPickerScreen.b.T0(mediaPickerScreen, MediaPickerScreen.F0[0]);
            if (!hhd.f(ax2Var2.b(), "MEDIA_GALLERY_WIDGET_PERMISSION_TAG")) {
                vgc vgcVar2 = new vgc(new MediaPickerPermissionWidget(mediaPickerScreen.c, null), null, null, null, false, -1);
                vgcVar2.d("MEDIA_GALLERY_WIDGET_PERMISSION_TAG");
                ax2Var2.a.R(vgcVar2);
            }
        }
        return jue.a;
    }
}
