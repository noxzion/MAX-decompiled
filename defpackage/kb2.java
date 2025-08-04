package defpackage;

import android.net.Uri;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.dialogs.share.media.ChatMediaDownloadBottomSheet;

/* loaded from: classes.dex */
public final class kb2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatMediaDownloadBottomSheet Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb2(Continuation continuation, ChatMediaDownloadBottomSheet chatMediaDownloadBottomSheet) {
        super(2, continuation);
        this.Y = chatMediaDownloadBottomSheet;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        kb2 kb2Var = (kb2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        kb2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        kb2 kb2Var = new kb2(continuation, this.Y);
        kb2Var.X = obj;
        return kb2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        wx3.H(obj);
        gk4 gk4Var = (gk4) this.X;
        boolean z = gk4Var instanceof fk4;
        ChatMediaDownloadBottomSheet chatMediaDownloadBottomSheet = this.Y;
        if (z) {
            chatMediaDownloadBottomSheet.r0(false);
            fk4 fk4Var = (fk4) gk4Var;
            Uri uri = fk4Var.a;
            ak4 ak4Var = fk4Var.b;
            switch (ak4Var.ordinal()) {
                case 0:
                    if (uri != null) {
                        String str = oyb.g;
                        oyb.Q(chatMediaDownloadBottomSheet.getContext(), uri, "video/*");
                        break;
                    }
                    break;
                case 1:
                    chatMediaDownloadBottomSheet.z0(otb.media_share_dialog_download_video_success, phc.n);
                    break;
                case 2:
                case 4:
                    if (uri != null) {
                        String str2 = oyb.g;
                        oyb.Q(chatMediaDownloadBottomSheet.getContext(), uri, "image/*");
                        break;
                    }
                    break;
                case 3:
                case 5:
                    chatMediaDownloadBottomSheet.z0(ak4Var == ak4.Z ? otb.media_share_dialog_download_gif_success : otb.media_share_dialog_download_photo_success, phc.n);
                    break;
                case 6:
                    if (uri != null) {
                        String str3 = oyb.g;
                        oyb.Q(chatMediaDownloadBottomSheet.getContext(), uri, "*/*");
                        break;
                    }
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } else {
            if (!(gk4Var instanceof ek4)) {
                throw new NoWhenBranchMatchedException();
            }
            int i = ((ek4) gk4Var).a;
            int i2 = phc.J;
            k77[] k77VarArr = ChatMediaDownloadBottomSheet.I0;
            chatMediaDownloadBottomSheet.z0(i, i2);
            chatMediaDownloadBottomSheet.r0(true);
        }
        od4 od4Var = chatMediaDownloadBottomSheet.F0;
        if (od4Var != null) {
            od4Var.a();
        }
        return jue.a;
    }
}
