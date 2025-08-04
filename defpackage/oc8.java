package defpackage;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.SystemClock;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.IMediaControllerCallback;
import android.support.v4.media.session.IMediaSession;
import android.text.TextUtils;
import android.view.KeyEvent;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class oc8 extends Binder implements mn6 {
    public static final /* synthetic */ int d = 0;
    public final AtomicReference c;

    public oc8(qc8 qc8Var) {
        attachInterface(this, IMediaSession.DESCRIPTOR);
        this.c = new AtomicReference(qc8Var);
    }

    @Override // defpackage.mn6
    public final void B0(c58 c58Var) {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void T(String str, Bundle bundle, tc8 tc8Var) {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void W(jn6 jn6Var) {
        pc8 pc8Var = (pc8) this.c.get();
        if (pc8Var == null || jn6Var == null) {
            return;
        }
        pc8Var.f.unregister(jn6Var);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (pc8Var.d) {
        }
    }

    @Override // defpackage.mn6
    public final void adjustVolume(int i, int i2, String str) {
        throw new AssertionError();
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // defpackage.mn6
    public final void fastForward() {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void g0(jn6 jn6Var) {
        pc8 pc8Var = (pc8) this.c.get();
        if (pc8Var == null || jn6Var == null) {
            return;
        }
        pc8Var.f.register(jn6Var, new pd8("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (pc8Var.d) {
        }
    }

    @Override // defpackage.mn6
    public final Bundle getExtras() {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final long getFlags() {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final PendingIntent getLaunchPendingIntent() {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final a88 getMetadata() {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final String getPackageName() {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final cya getPlaybackState() {
        pc8 pc8Var = (pc8) this.c.get();
        if (pc8Var == null) {
            return null;
        }
        cya cyaVar = pc8Var.g;
        a88 a88Var = pc8Var.i;
        if (cyaVar == null) {
            return cyaVar;
        }
        long j = cyaVar.b;
        long jA = -1;
        if (j == -1) {
            return cyaVar;
        }
        int i = cyaVar.a;
        if (i != 3 && i != 4 && i != 5) {
            return cyaVar;
        }
        if (cyaVar.w0 <= 0) {
            return cyaVar;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = ((long) (cyaVar.o * (jElapsedRealtime - r6))) + j;
        if (a88Var != null && a88Var.a.containsKey(MediaMetadataCompat.METADATA_KEY_DURATION)) {
            jA = a88Var.a(MediaMetadataCompat.METADATA_KEY_DURATION);
        }
        long j3 = (jA < 0 || j2 <= jA) ? j2 < 0 ? 0L : j2 : jA;
        ArrayList arrayList = new ArrayList();
        AbstractCollection abstractCollection = cyaVar.x0;
        if (abstractCollection != null) {
            arrayList.addAll(abstractCollection);
        }
        return new cya(cyaVar.a, j3, cyaVar.c, cyaVar.o, cyaVar.X, cyaVar.Y, cyaVar.Z, jElapsedRealtime, arrayList, cyaVar.y0, cyaVar.z0);
    }

    @Override // defpackage.mn6
    public final List getQueue() {
        return null;
    }

    @Override // defpackage.mn6
    public final CharSequence getQueueTitle() {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final int getRatingType() {
        return 0;
    }

    @Override // defpackage.mn6
    public final int getRepeatMode() {
        pc8 pc8Var = (pc8) this.c.get();
        if (pc8Var != null) {
            return pc8Var.j;
        }
        return -1;
    }

    @Override // defpackage.mn6
    public final Bundle getSessionInfo() {
        Bundle bundle;
        pc8 pc8Var = (pc8) this.c.get();
        if (pc8Var == null || (bundle = pc8Var.e) == null) {
            return null;
        }
        return new Bundle(bundle);
    }

    @Override // defpackage.mn6
    public final int getShuffleMode() {
        pc8 pc8Var = (pc8) this.c.get();
        if (pc8Var != null) {
            return pc8Var.k;
        }
        return -1;
    }

    @Override // defpackage.mn6
    public final String getTag() {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final gja getVolumeAttributes() {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final boolean isCaptioningEnabled() {
        return false;
    }

    @Override // defpackage.mn6
    public final boolean isTransportControlEnabled() {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void j(dyb dybVar, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void k0(c58 c58Var) {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void m(dyb dybVar) {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void next() {
        throw new AssertionError();
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1598968902) {
            parcel2.getClass();
            parcel2.writeString(IMediaSession.DESCRIPTOR);
            return true;
        }
        jn6 jn6Var = null;
        jn6 jn6Var2 = null;
        switch (i) {
            case 1:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                T(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? tc8.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 2:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                boolean zSendMediaButton = sendMediaButton(parcel.readInt() != 0 ? (KeyEvent) KeyEvent.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(zSendMediaButton ? 1 : 0);
                return true;
            case 3:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(IMediaControllerCallback.DESCRIPTOR);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof jn6)) {
                        in6 in6Var = new in6();
                        in6Var.c = strongBinder;
                        jn6Var2 = in6Var;
                    } else {
                        jn6Var2 = (jn6) iInterfaceQueryLocalInterface;
                    }
                }
                g0(jn6Var2);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 4:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(IMediaControllerCallback.DESCRIPTOR);
                    if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof jn6)) {
                        in6 in6Var2 = new in6();
                        in6Var2.c = strongBinder2;
                        jn6Var = in6Var2;
                    } else {
                        jn6Var = (jn6) iInterfaceQueryLocalInterface2;
                    }
                }
                W(jn6Var);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 5:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                boolean zIsTransportControlEnabled = isTransportControlEnabled();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(zIsTransportControlEnabled ? 1 : 0);
                return true;
            case 6:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                String packageName = getPackageName();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeString(packageName);
                return true;
            case 7:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                String tag = getTag();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeString(tag);
                return true;
            case 8:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                PendingIntent launchPendingIntent = getLaunchPendingIntent();
                parcel2.getClass();
                parcel2.writeNoException();
                if (launchPendingIntent != null) {
                    parcel2.writeInt(1);
                    launchPendingIntent.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            case 9:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                long flags = getFlags();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeLong(flags);
                return true;
            case 10:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                gja volumeAttributes = getVolumeAttributes();
                parcel2.getClass();
                parcel2.writeNoException();
                if (volumeAttributes != null) {
                    parcel2.writeInt(1);
                    volumeAttributes.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            case 11:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                adjustVolume(parcel.readInt(), parcel.readInt(), parcel.readString());
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                setVolumeTo(parcel.readInt(), parcel.readInt(), parcel.readString());
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 13:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                play();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                playFromMediaId(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                playFromSearch(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                playFromUri(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case LangUtils.HASH_SEED /* 17 */:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                skipToQueueItem(parcel.readLong());
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 18:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                pause();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 19:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                stop();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 20:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                next();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 21:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                previous();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 22:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                fastForward();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 23:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                rewind();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                seekTo(parcel.readLong());
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 25:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                m(parcel.readInt() != 0 ? dyb.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 26:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                sendCustomAction(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 27:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                a88 metadata = getMetadata();
                parcel2.getClass();
                parcel2.writeNoException();
                if (metadata != null) {
                    parcel2.writeInt(1);
                    parcel2.writeBundle(metadata.a);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            case 28:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                cya playbackState = getPlaybackState();
                parcel2.getClass();
                parcel2.writeNoException();
                if (playbackState != null) {
                    parcel2.writeInt(1);
                    playbackState.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            case 29:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                List queue = getQueue();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeTypedList(queue);
                return true;
            case 30:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                CharSequence queueTitle = getQueueTitle();
                parcel2.getClass();
                parcel2.writeNoException();
                if (queueTitle != null) {
                    parcel2.writeInt(1);
                    TextUtils.writeToParcel(queueTitle, parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            case 31:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                Bundle extras = getExtras();
                parcel2.getClass();
                parcel2.writeNoException();
                if (extras != null) {
                    parcel2.writeInt(1);
                    extras.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            case 32:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                int ratingType = getRatingType();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(ratingType);
                return true;
            case 33:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                prepare();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 34:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                prepareFromMediaId(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 35:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                prepareFromSearch(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 36:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                prepareFromUri(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case LangUtils.HASH_OFFSET /* 37 */:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                int repeatMode = getRepeatMode();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(repeatMode);
                return true;
            case 38:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 39:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                setRepeatMode(parcel.readInt());
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case SavedMessagesIconDrawable.SMALL_SIZE /* 40 */:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                parcel.readInt();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 41:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                B0(parcel.readInt() != 0 ? c58.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 42:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                t0(parcel.readInt() != 0 ? c58.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 43:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                k0(parcel.readInt() != 0 ? c58.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 44:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                removeQueueItemAt(parcel.readInt());
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 45:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                boolean zIsCaptioningEnabled = isCaptioningEnabled();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(zIsCaptioningEnabled ? 1 : 0);
                return true;
            case 46:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                setCaptioningEnabled(parcel.readInt() != 0);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 47:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                int shuffleMode = getShuffleMode();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(shuffleMode);
                return true;
            case 48:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                setShuffleMode(parcel.readInt());
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 49:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                setPlaybackSpeed(parcel.readFloat());
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 50:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                Bundle sessionInfo = getSessionInfo();
                parcel2.getClass();
                parcel2.writeNoException();
                if (sessionInfo != null) {
                    parcel2.writeInt(1);
                    sessionInfo.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            case 51:
                parcel.enforceInterface(IMediaSession.DESCRIPTOR);
                j(parcel.readInt() != 0 ? dyb.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }

    @Override // defpackage.mn6
    public final void pause() {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void play() {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void playFromMediaId(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void playFromSearch(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void playFromUri(Uri uri, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void prepare() {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void prepareFromMediaId(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void prepareFromSearch(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void prepareFromUri(Uri uri, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void previous() {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void removeQueueItemAt(int i) {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void rewind() {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void seekTo(long j) {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void sendCustomAction(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final boolean sendMediaButton(KeyEvent keyEvent) {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void setCaptioningEnabled(boolean z) {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void setPlaybackSpeed(float f) {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void setRepeatMode(int i) {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void setShuffleMode(int i) {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void setVolumeTo(int i, int i2, String str) {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void skipToQueueItem(long j) {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void stop() {
        throw new AssertionError();
    }

    @Override // defpackage.mn6
    public final void t0(c58 c58Var, int i) {
        throw new AssertionError();
    }
}
