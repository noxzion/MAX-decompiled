package defpackage;

import android.media.Rating;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class dyb implements Parcelable {
    public static final Parcelable.Creator<dyb> CREATOR = new x3b(10);
    public final int a;
    public final float b;
    public Object c;

    public dyb(int i, float f) {
        this.a = i;
        this.b = f;
    }

    public static dyb a(Object obj) {
        dyb dybVar;
        dyb dybVar2 = null;
        if (obj != null) {
            Rating rating = (Rating) obj;
            int ratingStyle = rating.getRatingStyle();
            if (!rating.isRated()) {
                switch (ratingStyle) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        dybVar2 = new dyb(ratingStyle, -1.0f);
                        break;
                }
            } else {
                switch (ratingStyle) {
                    case 1:
                        dybVar = new dyb(1, rating.hasHeart() ? 1.0f : 0.0f);
                        dybVar2 = dybVar;
                        break;
                    case 2:
                        dybVar = new dyb(2, rating.isThumbUp() ? 1.0f : 0.0f);
                        dybVar2 = dybVar;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        dybVar2 = d(ratingStyle, rating.getStarRating());
                        break;
                    case 6:
                        float percentRating = rating.getPercentRating();
                        if (percentRating >= 0.0f && percentRating <= 100.0f) {
                            dybVar2 = new dyb(6, percentRating);
                            break;
                        }
                        break;
                    default:
                        return null;
                }
            }
            dybVar2.getClass();
            dybVar2.c = obj;
        }
        return dybVar2;
    }

    public static dyb d(int i, float f) {
        float f2;
        if (i == 3) {
            f2 = 3.0f;
        } else if (i == 4) {
            f2 = 4.0f;
        } else {
            if (i != 5) {
                return null;
            }
            f2 = 5.0f;
        }
        if (f < 0.0f || f > f2) {
            return null;
        }
        return new dyb(i, f);
    }

    public final float b() {
        int i = this.a;
        if ((i == 3 || i == 4 || i == 5) && c()) {
            return this.b;
        }
        return -1.0f;
    }

    public final boolean c() {
        return this.b >= 0.0f;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.a);
        sb.append(" rating=");
        float f = this.b;
        sb.append(f < 0.0f ? "unrated" : String.valueOf(f));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeFloat(this.b);
    }
}
