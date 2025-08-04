package defpackage;

import android.widget.EditText;
import androidx.appcompat.widget.SwitchCompat;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class iv4 extends nt4 {
    public final /* synthetic */ int a = 0;
    public final WeakReference b;

    public iv4(EditText editText) {
        this.b = new WeakReference(editText);
    }

    @Override // defpackage.nt4
    public void h(Throwable th) {
        switch (this.a) {
            case 1:
                SwitchCompat switchCompat = (SwitchCompat) this.b.get();
                if (switchCompat != null) {
                    switchCompat.d();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.nt4
    public final void i() {
        switch (this.a) {
            case 0:
                kv4.a((EditText) this.b.get(), 1);
                break;
            default:
                SwitchCompat switchCompat = (SwitchCompat) this.b.get();
                if (switchCompat != null) {
                    switchCompat.d();
                    break;
                }
                break;
        }
    }

    public iv4(SwitchCompat switchCompat) {
        this.b = new WeakReference(switchCompat);
    }
}
