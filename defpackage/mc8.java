package defpackage;

import android.content.Intent;
import android.media.Rating;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes.dex */
public final class mc8 extends MediaSession.Callback {
    public final /* synthetic */ m18 a;

    public mc8(m18 m18Var) {
        this.a = m18Var;
    }

    public final pc8 a() {
        pc8 pc8Var;
        synchronized (this.a.a) {
            pc8Var = (pc8) ((WeakReference) this.a.c).get();
        }
        if (pc8Var == null || this.a != pc8Var.getCallback()) {
            return null;
        }
        return pc8Var;
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        i1f i1fVar;
        pc8 pc8VarA = a();
        if (pc8VarA == null) {
            return;
        }
        vc8.a(bundle);
        try {
            if (str.equals(MediaControllerCompat.COMMAND_GET_EXTRA_BINDER)) {
                if (resultReceiver != null) {
                    Bundle bundle2 = new Bundle();
                    uc8 uc8Var = pc8VarA.c;
                    mn6 mn6VarA = uc8Var.a();
                    bundle2.putBinder(MediaSessionCompat.KEY_EXTRA_BINDER, mn6VarA == null ? null : mn6VarA.asBinder());
                    synchronized (uc8Var.a) {
                        i1fVar = uc8Var.o;
                    }
                    fja.x(bundle2, i1fVar);
                    resultReceiver.send(0, bundle2);
                }
            } else if (str.equals(MediaControllerCompat.COMMAND_ADD_QUEUE_ITEM)) {
                if (bundle != null) {
                    this.a.f((c58) wa7.a(bundle.getParcelable(MediaControllerCompat.COMMAND_ARGUMENT_MEDIA_DESCRIPTION), c58.CREATOR));
                }
            } else if (str.equals(MediaControllerCompat.COMMAND_ADD_QUEUE_ITEM_AT)) {
                if (bundle != null) {
                    this.a.g((c58) wa7.a(bundle.getParcelable(MediaControllerCompat.COMMAND_ARGUMENT_MEDIA_DESCRIPTION), c58.CREATOR), bundle.getInt(MediaControllerCompat.COMMAND_ARGUMENT_INDEX));
                }
            } else if (str.equals(MediaControllerCompat.COMMAND_REMOVE_QUEUE_ITEM)) {
                if (bundle != null) {
                    this.a.u((c58) wa7.a(bundle.getParcelable(MediaControllerCompat.COMMAND_ARGUMENT_MEDIA_DESCRIPTION), c58.CREATOR));
                }
            } else if (str.equals(MediaControllerCompat.COMMAND_REMOVE_QUEUE_ITEM_AT)) {
                List list = pc8VarA.h;
                if (list != null && bundle != null) {
                    int i = bundle.getInt(MediaControllerCompat.COMMAND_ARGUMENT_INDEX, -1);
                    sc8 sc8Var = (i < 0 || i >= list.size()) ? null : (sc8) list.get(i);
                    if (sc8Var != null) {
                        this.a.u(sc8Var.a);
                    }
                }
            } else {
                this.a.h(str, bundle, resultReceiver);
            }
        } catch (BadParcelableException unused) {
        }
        pc8VarA.a(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onCustomAction(String str, Bundle bundle) {
        pc8 pc8VarA = a();
        if (pc8VarA == null) {
            return;
        }
        vc8.a(bundle);
        try {
            boolean zEquals = str.equals(MediaSessionCompat.ACTION_PLAY_FROM_URI);
            m18 m18Var = this.a;
            if (zEquals) {
                if (bundle != null) {
                    Uri uri = (Uri) bundle.getParcelable(MediaSessionCompat.ACTION_ARGUMENT_URI);
                    Bundle bundle2 = bundle.getBundle(MediaSessionCompat.ACTION_ARGUMENT_EXTRAS);
                    vc8.a(bundle2);
                    m18Var.p(uri, bundle2);
                }
            } else if (str.equals(MediaSessionCompat.ACTION_PREPARE)) {
                m18Var.q();
            } else if (str.equals(MediaSessionCompat.ACTION_PREPARE_FROM_MEDIA_ID)) {
                if (bundle != null) {
                    String string = bundle.getString(MediaSessionCompat.ACTION_ARGUMENT_MEDIA_ID);
                    Bundle bundle3 = bundle.getBundle(MediaSessionCompat.ACTION_ARGUMENT_EXTRAS);
                    vc8.a(bundle3);
                    m18Var.r(string, bundle3);
                }
            } else if (str.equals(MediaSessionCompat.ACTION_PREPARE_FROM_SEARCH)) {
                if (bundle != null) {
                    String string2 = bundle.getString(MediaSessionCompat.ACTION_ARGUMENT_QUERY);
                    Bundle bundle4 = bundle.getBundle(MediaSessionCompat.ACTION_ARGUMENT_EXTRAS);
                    vc8.a(bundle4);
                    m18Var.s(string2, bundle4);
                }
            } else if (str.equals(MediaSessionCompat.ACTION_PREPARE_FROM_URI)) {
                if (bundle != null) {
                    Uri uri2 = (Uri) bundle.getParcelable(MediaSessionCompat.ACTION_ARGUMENT_URI);
                    Bundle bundle5 = bundle.getBundle(MediaSessionCompat.ACTION_ARGUMENT_EXTRAS);
                    vc8.a(bundle5);
                    m18Var.t(uri2, bundle5);
                }
            } else if (str.equals(MediaSessionCompat.ACTION_SET_CAPTIONING_ENABLED)) {
                if (bundle != null) {
                    bundle.getBoolean(MediaSessionCompat.ACTION_ARGUMENT_CAPTIONING_ENABLED);
                    m18Var.getClass();
                }
            } else if (str.equals(MediaSessionCompat.ACTION_SET_REPEAT_MODE)) {
                if (bundle != null) {
                    m18Var.A(bundle.getInt(MediaSessionCompat.ACTION_ARGUMENT_REPEAT_MODE));
                }
            } else if (str.equals(MediaSessionCompat.ACTION_SET_SHUFFLE_MODE)) {
                if (bundle != null) {
                    m18Var.B(bundle.getInt(MediaSessionCompat.ACTION_ARGUMENT_SHUFFLE_MODE));
                }
            } else if (str.equals(MediaSessionCompat.ACTION_SET_RATING)) {
                if (bundle != null) {
                    dyb dybVar = (dyb) wa7.a(bundle.getParcelable(MediaSessionCompat.ACTION_ARGUMENT_RATING), dyb.CREATOR);
                    vc8.a(bundle.getBundle(MediaSessionCompat.ACTION_ARGUMENT_EXTRAS));
                    m18Var.z(dybVar);
                }
            } else if (!str.equals(MediaSessionCompat.ACTION_SET_PLAYBACK_SPEED)) {
                m18Var.i(str, bundle);
            } else if (bundle != null) {
                m18Var.x(bundle.getFloat(MediaSessionCompat.ACTION_ARGUMENT_PLAYBACK_SPEED, 1.0f));
            }
        } catch (BadParcelableException unused) {
        }
        pc8VarA.a(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onFastForward() {
        pc8 pc8VarA = a();
        if (pc8VarA == null) {
            return;
        }
        this.a.j();
        pc8VarA.a(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final boolean onMediaButtonEvent(Intent intent) {
        pc8 pc8VarA = a();
        if (pc8VarA == null) {
            return false;
        }
        boolean zK = this.a.k(intent);
        pc8VarA.a(null);
        return zK || super.onMediaButtonEvent(intent);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPause() {
        pc8 pc8VarA = a();
        if (pc8VarA == null) {
            return;
        }
        this.a.l();
        pc8VarA.a(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlay() {
        pc8 pc8VarA = a();
        if (pc8VarA == null) {
            return;
        }
        this.a.m();
        pc8VarA.a(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromMediaId(String str, Bundle bundle) {
        pc8 pc8VarA = a();
        if (pc8VarA == null) {
            return;
        }
        vc8.a(bundle);
        this.a.n(str, bundle);
        pc8VarA.a(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromSearch(String str, Bundle bundle) {
        pc8 pc8VarA = a();
        if (pc8VarA == null) {
            return;
        }
        vc8.a(bundle);
        this.a.o(str, bundle);
        pc8VarA.a(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromUri(Uri uri, Bundle bundle) {
        pc8 pc8VarA = a();
        if (pc8VarA == null) {
            return;
        }
        vc8.a(bundle);
        this.a.p(uri, bundle);
        pc8VarA.a(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepare() {
        pc8 pc8VarA = a();
        if (pc8VarA == null) {
            return;
        }
        this.a.q();
        pc8VarA.a(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromMediaId(String str, Bundle bundle) {
        pc8 pc8VarA = a();
        if (pc8VarA == null) {
            return;
        }
        vc8.a(bundle);
        this.a.r(str, bundle);
        pc8VarA.a(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromSearch(String str, Bundle bundle) {
        pc8 pc8VarA = a();
        if (pc8VarA == null) {
            return;
        }
        vc8.a(bundle);
        this.a.s(str, bundle);
        pc8VarA.a(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromUri(Uri uri, Bundle bundle) {
        pc8 pc8VarA = a();
        if (pc8VarA == null) {
            return;
        }
        vc8.a(bundle);
        this.a.t(uri, bundle);
        pc8VarA.a(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onRewind() {
        pc8 pc8VarA = a();
        if (pc8VarA == null) {
            return;
        }
        this.a.v();
        pc8VarA.a(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSeekTo(long j) {
        pc8 pc8VarA = a();
        if (pc8VarA == null) {
            return;
        }
        this.a.w(j);
        pc8VarA.a(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSetPlaybackSpeed(float f) {
        pc8 pc8VarA = a();
        if (pc8VarA == null) {
            return;
        }
        this.a.x(f);
        pc8VarA.a(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSetRating(Rating rating) {
        pc8 pc8VarA = a();
        if (pc8VarA == null) {
            return;
        }
        this.a.y(dyb.a(rating));
        pc8VarA.a(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToNext() {
        pc8 pc8VarA = a();
        if (pc8VarA == null) {
            return;
        }
        this.a.C();
        pc8VarA.a(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToPrevious() {
        pc8 pc8VarA = a();
        if (pc8VarA == null) {
            return;
        }
        this.a.D();
        pc8VarA.a(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToQueueItem(long j) {
        pc8 pc8VarA = a();
        if (pc8VarA == null) {
            return;
        }
        this.a.E(j);
        pc8VarA.a(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onStop() {
        pc8 pc8VarA = a();
        if (pc8VarA == null) {
            return;
        }
        this.a.F();
        pc8VarA.a(null);
    }
}
