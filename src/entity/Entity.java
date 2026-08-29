package entity;

import java.awt.Graphics2D;
import java.util.ArrayList;

public abstract class Entity {
	protected int x, y;
	protected int[] hit = new int[4];
	protected int hitboxDirection;

	public boolean isTouching(Entity e, int Xpos, int Ypos) {
		int[] hits = e.getHitbox();

		if (Xpos >= hits[0] && Xpos <= (hits[0] + hits[2]) && Ypos >= hits[1] && Ypos <= (hits[1] + hits[3])) {
			return true;
		}
		return false;
	}

	public boolean touch(Entity input) {
		int[] hite = input.getHitbox();
		int[] inputX = new int[] { hite[0], hite[0], hite[0] + hite[2], hite[0] + hite[2] }; // first 2 is left x coord,
																								// 2nd 2 are right x
																								// coord
		int[] inputY = new int[] { hite[1], hite[1] + hite[3], hite[1], hite[1] + hite[3] }; // 1 and 3 are top y, 2 and
																								// 4 are bottom y

		int[] thisX = new int[] { hit[0], hit[0], hit[0] + hit[2], hit[0] + hit[2] };
		int[] thisY = new int[] { hit[1], hit[1] + hit[3], hit[1], hit[1] + hit[3] };

		for (int i = 0; i < 4; i++) {
			if (isTouching(input, thisX[i], thisY[i]) || input.isTouching(this, inputX[i], inputY[i])) {
				return true;
			}
		}
		return false;
	}
	public boolean touch(Entity input, int seg) { // 1=top, 2=right, 3=bottom, 4=left
		return touch(input, seg, hit);
	}

//	public boolean touch(Entity input, int seg) { // 1=top, 2=right, 3=bottom, 4=left
//		int[] hite = input.getHitbox();
//		boolean horizontal = false;
//		int[] inputX = new int[] { hite[0], hite[0], hite[0] + hite[2], hite[0] + hite[2] }; // first 2 is left x coord,
//																								// 2nd 2 are right x
//																								// coord
//		int[] inputY = new int[] { hite[1], hite[1] + hite[3], hite[1], hite[1] + hite[3] }; // 1 and 3 are top y, 2 and
//																								// 4 are bottom y
//
//		int fx, fy, sx, sy;
//
//		if (seg == 1) { //top
//			fx = hit[0];
//			fy = hit[1];
//			sx = hit[0] + hit[2];
//			sy = hit[1];
//			horizontal = true;
//		} else if (seg == 2) { //right
//			fx = hit[0] + hit[2];
//			sx = hit[0] + hit[2];
//			fy = hit[1];
//			sy = hit[1] + hit[3];
//		} else if (seg == 3) { //bottom
//			fx = hit[0];
//			sx = hit[0] + hit[2];
//			fy = hit[1] + hit[3];
//			sy = hit[1] + hit[3];
//			horizontal = true;
//		} else { //left
//			fx = hit[0];
//			sx = hit[0];
//			fy = hit[1];
//			sy = hit[1] + hit[3];
//		}
//		if (isTouching(input, fx, fy) || isTouching(input, sx, sy)) {
//			return true;
//		} else if (horizontal){
//			if ((hite[0] < sx && hite[0] > fx) && (fy - hite[1] >= 0 && fy - hite[1] <= hite[3])) {
//				return true;
//			}
//			return (((hite[0] + hite[2]) < sx && (hite[0] + hite[2]) > fx)
//					&& (fy - hite[1] >= 0 && fy - hite[1] <= hite[3]));
//		} else {
//			if((hite[1]<sy&&hite[1]>fy)&&(fx-hite[0]>=0&&fx-hite[0]<=hite[2])) {
//				return true;
//			}
//			return(((hite[1]+hite[3])<sy&&hite[1]+hite[3]>fy) && (fx-hite[0]>=0&&fx-hite[0]<=hite[2]));
//		}
//	}
	
	public boolean touch(Entity input, int seg, int[] hit) { // 1=top, 2=right, 3=bottom, 4=left
		int[] hite = input.getHitbox();
		boolean horizontal = false;
		int[] inputX = new int[] { hite[0], hite[0], hite[0] + hite[2], hite[0] + hite[2] }; // first 2 is left x coord,
																								// 2nd 2 are right x
																								// coord
		int[] inputY = new int[] { hite[1], hite[1] + hite[3], hite[1], hite[1] + hite[3] }; // 1 and 3 are top y, 2 and
																								// 4 are bottom y

		int fx, fy, sx, sy;

		if (seg == 1) { //top
			fx = hit[0];
			fy = hit[1];
			sx = hit[0] + hit[2];
			sy = hit[1];
			horizontal = true;
		} else if (seg == 2) { //right
			fx = hit[0] + hit[2];
			sx = hit[0] + hit[2];
			fy = hit[1];
			sy = hit[1] + hit[3];
		} else if (seg == 3) { //bottom
			fx = hit[0];
			sx = hit[0] + hit[2];
			fy = hit[1] + hit[3];
			sy = hit[1] + hit[3];
			horizontal = true;
		} else { //left
			fx = hit[0];
			sx = hit[0];
			fy = hit[1];
			sy = hit[1] + hit[3];
		}
		if (isTouching(input, fx, fy) || isTouching(input, sx, sy)) {
			return true;
		} else if (horizontal){
			if ((hite[0] < sx && hite[0] > fx) && (fy - hite[1] >= 0 && fy - hite[1] <= hite[3])) {
				return true;
			}
			return (((hite[0] + hite[2]) < sx && (hite[0] + hite[2]) > fx)
					&& (fy - hite[1] >= 0 && fy - hite[1] <= hite[3]));
		} else {
			if((hite[1]<sy&&hite[1]>fy)&&(fx-hite[0]>=0&&fx-hite[0]<=hite[2])) {
				return true;
			}
			return(((hite[1]+hite[3])<sy&&hite[1]+hite[3]>fy) && (fx-hite[0]>=0&&fx-hite[0]<=hite[2]));
		}
	}

	public abstract void setHitbox(int x, int y, int w, int h);

	public abstract int[] getHitbox(); // returns array with top left x, top left y, width, height

	public static ArrayList<Entity> allThings = new ArrayList<Entity>(); // Add entities to list

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public int[] getHit() {
		return hit;
	}

	public void setHit(int[] hit) {
		this.hit = hit;
	}

	public int getHitboxDirection() {
		return hitboxDirection;
	}

	public void setHitboxDirection(int hitboxDirection) {
		this.hitboxDirection = hitboxDirection;
	}

	public static ArrayList<Entity> getAllThings() {
		return allThings;
	}

	public static void setAllThings(ArrayList<Entity> allThings) {
		Entity.allThings = allThings;
	}

	public abstract void draw(Graphics2D g2);

	public abstract void update();

}