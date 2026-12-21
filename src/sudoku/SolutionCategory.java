/*
 * Copyright (C) 2008-12  Bernhard Hobiger
 *
 * This file is part of HoDoKu.
 *
 * HoDoKu is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * HoDoKu is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with HoDoKu. If not, see <http://www.gnu.org/licenses/>.
 */

package sudoku;

/**
 *
 * @author hobiwan
 */
public enum SolutionCategory {
	SINGLES,
	INTERSECTIONS,
	SUBSETS,
	BASIC_FISH,
	FINNED_BASIC_FISH,
	FRANKEN_FISH,
	FINNED_FRANKEN_FISH,
	MUTANT_FISH,
	FINNED_MUTANT_FISH,
	SINGLE_DIGIT_PATTERNS,
	COLORING,
	UNIQUENESS,
	CHAINS_AND_LOOPS,
	WINGS,
	ALMOST_LOCKED_SETS,
	ENUMERATIONS,
	MISCELLANEOUS,
	LAST_RESORT;

	/**
	 * Overrides the localized name if set via {@link #setCategoryName(String)}.
	 */
	private String categoryName;

	@Override
	public String toString() {
		return "enum SolutionCategory: " + getCategoryName();
	}

	/**
	 * Returns the localized category name. The bundle is looked up on every call
	 * (ResourceBundle caches it), so the name follows the language chosen in
	 * HoDoKu rather than the locale active when this enum was first loaded.
	 */
	public String getCategoryName() {
		if (categoryName != null) {
			return categoryName;
		}
		return java.util.ResourceBundle.getBundle("intl/SolutionCategory").getString(name());
	}

	public void setCategoryName(String name) {
		categoryName = name;
	}

	public boolean isFish() {
		if (this == BASIC_FISH || this == FINNED_BASIC_FISH || this == FRANKEN_FISH || this == FINNED_FRANKEN_FISH
				|| this == MUTANT_FISH || this == FINNED_MUTANT_FISH) {
			return true;
		}
		return false;
	}
}
