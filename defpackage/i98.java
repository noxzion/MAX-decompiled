package defpackage;

import android.content.Intent;
import kotlin.coroutines.Continuation;
import one.me.mediapicker.MediaPickerScreen;
import ru.ok.messages.views.ActAvatarCrop;

/* loaded from: classes2.dex */
public final class i98 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MediaPickerScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i98(Continuation continuation, MediaPickerScreen mediaPickerScreen) {
        super(2, continuation);
        this.Y = mediaPickerScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        i98 i98Var = (i98) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        i98Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        i98 i98Var = new i98(continuation, this.Y);
        i98Var.X = obj;
        return i98Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        if (sg9Var instanceof d98) {
            MediaPickerScreen mediaPickerScreen = this.Y;
            Intent intent = new Intent(mediaPickerScreen.getContext(), (Class<?>) ActAvatarCrop.class);
            d98 d98Var = (d98) sg9Var;
            intent.putExtra("ru.ok.tamtam.extra.URI", d98Var.b);
            intent.putExtra("ru.ok.tamtam.extra.FILE_PATH", d98Var.c);
            intent.putExtra("ru.ok.tamtam.extra.SHOW_RECAPTURE", true);
            intent.putExtra("ru.ok.tamtam.extra.FOR_CHAT_BACKGROUND", false);
            mediaPickerScreen.startActivityForResult(intent, 666);
        }
        return jue.a;
    }
}
