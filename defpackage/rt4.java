package defpackage;

import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;

/* loaded from: classes.dex */
public final class rt4 implements x84 {
    public final /* synthetic */ pc7 a;
    public final /* synthetic */ EmojiCompatInitializer b;

    public rt4(EmojiCompatInitializer emojiCompatInitializer, pc7 pc7Var) {
        this.b = emojiCompatInitializer;
        this.a = pc7Var;
    }

    @Override // defpackage.x84
    public final void onResume(nc7 nc7Var) {
        this.b.getClass();
        w93.a(Looper.getMainLooper()).postDelayed(new qzf(3), 500L);
        this.a.f(this);
    }
}
