package defpackage;

import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.a;
import kotlin.coroutines.Continuation;
import ru.ok.messages.views.ActAvatarCrop;

/* loaded from: classes2.dex */
public final class eqd extends l5e implements i26 {
    public final /* synthetic */ a X;
    public final /* synthetic */ Uri Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eqd(a aVar, Uri uri, String str, Continuation continuation) {
        super(2, continuation);
        this.X = aVar;
        this.Y = uri;
        this.Z = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        eqd eqdVar = (eqd) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        eqdVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new eqd(this.X, this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        int i = ActAvatarCrop.h1;
        a aVar = this.X;
        if (aVar.c0() != null) {
            Intent intent = new Intent(aVar.c0(), (Class<?>) ActAvatarCrop.class);
            intent.putExtra("ru.ok.tamtam.extra.URI", this.Y);
            intent.putExtra("ru.ok.tamtam.extra.FILE_PATH", this.Z);
            intent.putExtra("ru.ok.tamtam.extra.SHOW_RECAPTURE", false);
            intent.addFlags(65536);
            intent.putExtra("ru.ok.tamtam.extra.NO_ANIM ", true);
            intent.putExtra("ru.ok.tamtam.extra.FOR_CHAT_BACKGROUND", true);
            aVar.e1(intent, 666, null);
        }
        return jue.a;
    }
}
