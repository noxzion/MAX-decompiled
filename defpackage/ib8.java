package defpackage;

import android.view.KeyEvent;
import android.widget.SeekBar;
import androidx.mediarouter.app.e;

/* loaded from: classes.dex */
public final class ib8 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ ib8(KeyEvent.Callback callback, int i) {
        this.a = i;
        this.b = callback;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        switch (this.a) {
            case 0:
                if (z) {
                    xb8 xb8Var = (xb8) seekBar.getTag();
                    e eVar = (e) ((jb8) this.b).K0.get(xb8Var.c);
                    if (eVar != null) {
                        eVar.B(i == 0);
                    }
                    xb8Var.j(i);
                    break;
                }
                break;
            default:
                mya myaVar = (mya) this.b;
                if (!z || !myaVar.z0) {
                    myaVar.x0.setVisibility(8);
                    break;
                } else {
                    lya lyaVar = myaVar.A0;
                    if (lyaVar != null) {
                        ((cw6) lyaVar).F0.g(new gs3(i));
                    }
                    f4f f4fVar = myaVar.x0;
                    f4fVar.b.setText(d8.a(i));
                    mza mzaVar = myaVar.w0;
                    f4fVar.setTranslationX(Math.min((mzaVar.getWidth() - myaVar.o.getWidth()) - f4fVar.getWidth(), Math.max(myaVar.c.getWidth(), (mzaVar.getThumbOffset() + (myaVar.getPaddingLeft() + mzaVar.getThumb().getBounds().centerX())) - (f4fVar.getWidth() / 2.0f))));
                    break;
                }
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        switch (this.a) {
            case 0:
                jb8 jb8Var = (jb8) this.b;
                if (jb8Var.L0 != null) {
                    jb8Var.G0.removeMessages(2);
                }
                jb8Var.L0 = (xb8) seekBar.getTag();
                break;
            default:
                lya listener = ((mya) this.b).getListener();
                if (listener != null) {
                    ((cw6) listener).F0.g(hs3.a);
                    break;
                }
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        switch (this.a) {
            case 0:
                ((jb8) this.b).G0.sendEmptyMessageDelayed(2, 500L);
                break;
            default:
                mya myaVar = (mya) this.b;
                lya listener = myaVar.getListener();
                if (listener != null) {
                    ((cw6) listener).F0.g(new is3(seekBar.getProgress()));
                }
                myaVar.x0.setVisibility(8);
                break;
        }
    }
}
