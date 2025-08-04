package defpackage;

import android.view.View;
import ru.ok.messages.media.attaches.AudioAttachView;
import ru.ok.messages.media.audio.AudioListenView;

/* loaded from: classes2.dex */
public final /* synthetic */ class c20 implements View.OnLongClickListener {
    public final /* synthetic */ int a;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        switch (this.a) {
            case 0:
                int i = AudioAttachView.A0;
                break;
            default:
                int i2 = AudioListenView.F0;
                break;
        }
        return true;
    }
}
