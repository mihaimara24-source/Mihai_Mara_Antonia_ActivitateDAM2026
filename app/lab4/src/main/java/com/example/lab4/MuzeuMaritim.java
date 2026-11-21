package com.example.lab4;

import android.os.Parcel;
import android.os.Parcelable;

public class MuzeuMaritim implements Parcelable {
    private String denumire;
    private int anInfiintare;
    private String categorieBilet;
    private boolean areGhid;

    public MuzeuMaritim() {
    }

    protected MuzeuMaritim(Parcel in) {
        denumire = in.readString();
        anInfiintare = in.readInt();
        categorieBilet = in.readString();
        areGhid = in.readByte() != 0;
    }

    public static final Creator<MuzeuMaritim> CREATOR = new Creator<MuzeuMaritim>() {
        @Override
        public MuzeuMaritim createFromParcel(Parcel in) {
            return new MuzeuMaritim(in);
        }

        @Override
        public MuzeuMaritim[] newArray(int size) {
            return new MuzeuMaritim[size];
        }
    };

    public String getDenumire() { return denumire; }
    public void setDenumire(String denumire) { this.denumire = denumire; }

    public int getAnInfiintare() { return anInfiintare; }
    public void setAnInfiintare(int anInfiintare) { this.anInfiintare = anInfiintare; }

    public String getCategorieBilet() { return categorieBilet; }
    public void setCategorieBilet(String categorieBilet) { this.categorieBilet = categorieBilet; }

    public boolean isAreGhid() { return areGhid; }
    public void setAreGhid(boolean areGhid) { this.areGhid = areGhid; }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(denumire);
        dest.writeInt(anInfiintare);
        dest.writeString(categorieBilet);
        dest.writeByte((byte) (areGhid ? 1 : 0));
    }

    @Override
    public String toString() {
        return "Muzeu: " + denumire + "\n" +
               "An: " + anInfiintare + "\n" +
               "Ghid: " + (areGhid ? "Da" : "Nu") + "\n" +
               "Categorie: " + categorieBilet;
    }
}