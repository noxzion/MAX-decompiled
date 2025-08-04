package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import one.me.android.deeplink.LinkInterceptorWidget;
import one.me.android.externalcallback.ExternalCallbackWidget;
import one.me.android.join.JoinChatWidget;
import one.me.chats.picker.PickerChatController;
import one.me.chatscreen.ChatScreen;
import one.me.folders.edit.FolderEditScreen;
import one.me.sharedata.ShareDataPickerScreen;
import one.me.stickerssearch.StickersSearchScreen;
import one.me.stickersshowcase.StickersShowcaseScreen;

/* loaded from: classes.dex */
public final /* synthetic */ class q62 implements i34 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Bundle b;

    public /* synthetic */ q62(Bundle bundle, int i) {
        this.a = i;
        this.b = bundle;
    }

    @Override // defpackage.i34
    public final Object a() {
        switch (this.a) {
            case 0:
                return new ChatScreen(this.b);
            case 1:
                return new ChatScreen(this.b);
            case 2:
                return new ExternalCallbackWidget(x87.G0("params", this.b));
            case 3:
                return new FolderEditScreen(x87.G0("id", this.b));
            case 4:
                return new FolderEditScreen(x87.G0("id", this.b));
            case 5:
                Bundle bundle = this.b;
                return new JoinChatWidget(x87.E0("id", bundle), x87.G0("link", bundle), bundle.getString("title"), x87.B0("channel", bundle));
            case 6:
                Parcelable parcelable = this.b.getParcelable("link");
                if (parcelable == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                return new LinkInterceptorWidget((Uri) parcelable, null, 2, 0 == true ? 1 : 0);
            case 7:
                return new PickerChatController(this.b);
            case 8:
                return new ShareDataPickerScreen(this.b);
            case 9:
                return new StickersSearchScreen(this.b);
            default:
                return new StickersShowcaseScreen(this.b);
        }
    }
}
