package defpackage;

import android.widget.SeekBar;
import androidx.mediarouter.app.d;
import ru.ok.messages.settings.FrgBaseSettings;

/* loaded from: classes2.dex */
public final class rq0 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ int a;
    public final Object b;
    public final /* synthetic */ Object c;

    public rq0(sq0 sq0Var, FrgBaseSettings frgBaseSettings) {
        this.a = 0;
        this.c = sq0Var;
        this.b = frgBaseSettings;
    }

    private final void a(SeekBar seekBar, int i, boolean z) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        switch (this.a) {
            case 0:
                break;
            default:
                if (z) {
                    xb8 xb8Var = (xb8) seekBar.getTag();
                    int i2 = d.D1;
                    xb8Var.j(i);
                    break;
                }
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        switch (this.a) {
            case 0:
                ((sq0) this.c).L0 = true;
                break;
            default:
                d dVar = (d) this.c;
                if (dVar.a1 != null) {
                    dVar.Y0.removeCallbacks((vp6) this.b);
                }
                dVar.a1 = (xb8) seekBar.getTag();
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        switch (this.a) {
            case 0:
                sq0 sq0Var = (sq0) this.c;
                e4d e4dVar = sq0Var.K0;
                if (e4dVar != null) {
                    ((FrgBaseSettings) this.b).v1(e4dVar.a, Integer.valueOf(seekBar.getProgress()));
                }
                sq0Var.L0 = false;
                break;
            default:
                ((d) this.c).Y0.postDelayed((vp6) this.b, 500L);
                break;
        }
    }

    public rq0(d dVar) {
        this.a = 1;
        this.c = dVar;
        this.b = new vp6(12, this);
    }
}
