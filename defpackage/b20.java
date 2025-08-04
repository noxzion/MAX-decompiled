package defpackage;

import android.view.View;
import one.me.calllist.ui.CallHistoryScreen;
import one.me.keyboardmedia.MediaKeyboardWidget;
import one.me.profile.screens.avatars.ContactAvatarsScreen;
import one.me.settings.privacy.ui.onboarding.SafeModeOnboardingScreen;
import ru.ok.messages.media.attaches.AudioAttachView;
import ru.ok.messages.media.audio.AudioListenView;

/* loaded from: classes2.dex */
public final /* synthetic */ class b20 implements View.OnClickListener {
    public final /* synthetic */ int a;

    public /* synthetic */ b20(int i) {
        this.a = i;
    }

    private final void a(View view) {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                int i = AudioAttachView.A0;
                break;
            case 1:
                int i2 = AudioListenView.F0;
                break;
            case 2:
                k77[] k77VarArr = CallHistoryScreen.G0;
                j61.c.P1().b(":call-contact", null);
                break;
            case 3:
                k77[] k77VarArr2 = CallHistoryScreen.G0;
                j61.c.P1().b(":call-contact", null);
                break;
            case 4:
                k77[] k77VarArr3 = ContactAvatarsScreen.D0;
                break;
            case 5:
                k77[] k77VarArr4 = MediaKeyboardWidget.G0;
                b87.c.P1().b(":stickers/settings", null);
                break;
            case 6:
                break;
            default:
                int i3 = SafeModeOnboardingScreen.c;
                c9d.c.P1().b(":settings/privacy/pincode?mode=setup&replace_top=true", null);
                break;
        }
    }
}
